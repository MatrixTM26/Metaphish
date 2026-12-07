package com.metaphish.util;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public final class Logger {

    public enum Level {
        VERBOSE, DEBUG, INFO, WARN, ERROR
    }

    private static volatile Level   CurrentLevel   = Level.INFO;
    private static volatile boolean VerboseEnabled = false;
    private static volatile boolean FileEnabled    = false;
    private static volatile String  LogFilePath    = "logs/metaphish.log";
    private static volatile int     MaxEntries     = 1000;

    private static final BlockingQueue<String> FileQueue          = new ArrayBlockingQueue<>(4096);
    private static final DateTimeFormatter     TimestampFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private static Thread WriterThread;

    private static final int LabelColumnWidth = 26;
    private static final int ValueMaxWidth    = 52;
    private static final int SeparatorWidth   = 64;

    private Logger() {}

    public static void Configure(String LevelName, boolean IsVerbose, boolean EnableFile, String FilePath, int MaxEnt) {
        CurrentLevel   = ParseLevel(LevelName);
        VerboseEnabled = IsVerbose;
        FileEnabled    = EnableFile;
        LogFilePath    = FilePath;
        MaxEntries     = MaxEnt;
        if (EnableFile) StartFileWriter(FilePath);
    }

    private static Level ParseLevel(String LevelName) {
        try {
            return Level.valueOf(LevelName.toUpperCase());
        } catch (Exception Ignored) {
            return Level.INFO;
        }
    }

    private static void StartFileWriter(String Path) {
        java.nio.file.Path Parent = Paths.get(Path).getParent();
        if (Parent != null) {
            try { Files.createDirectories(Parent); } catch (Exception Ignored) {}
        }
        WriterThread = new Thread(() -> {
            try (BufferedWriter Writer = new BufferedWriter(new FileWriter(Path, true))) {
                while (!Thread.currentThread().isInterrupted()) {
                    try {
                        Writer.write(FileQueue.take());
                        Writer.newLine();
                        Writer.flush();
                    } catch (InterruptedException Interrupted) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                }
            } catch (IOException WriteException) {
                System.out.println(AnsiColor.White + "[" + AnsiColor.BrightRed + "ERROR" + AnsiColor.White + "] "
                        + "Log file writer failed: " + WriteException.getMessage() + AnsiColor.Reset);
            }
        }, "MetaphishLogFileWriter");
        WriterThread.setDaemon(true);
        WriterThread.start();
    }

    private static String Timestamp() {
        return LocalDateTime.now().format(TimestampFormatter);
    }

    private static String Format(String Message, Object... Args) {
        if (Args == null || Args.length == 0) return Message.replace("%n", System.lineSeparator());
        try {
            return String.format(Message, Args);
        } catch (java.util.IllegalFormatException FormatException) {
            return Message + " [FORMAT_ERROR: " + FormatException.getMessage() + "]";
        }
    }

    private static void Emit(Level MessageLevel, String PlainTag, String LevelColor, String Message, Object[] Args) {
        if (MessageLevel.ordinal() < CurrentLevel.ordinal()) return;
        String Formatted = Format(Message, Args);
        String ColorLine = AnsiColor.White + "[" + LevelColor + PlainTag + AnsiColor.White + "] " + Formatted + AnsiColor.Reset;
        String PlainLine = "[" + Timestamp() + "] [" + PlainTag + "] " + Formatted;
        System.out.println(ColorLine);
        if (FileEnabled) FileQueue.offer(PlainLine);
    }

    public static void Info(String Message, Object... Args) {
        Emit(Level.INFO, "INFO", AnsiColor.Blue, Message, Args);
    }

    public static void Warn(String Message, Object... Args) {
        Emit(Level.WARN, "WARN", AnsiColor.Yellow, Message, Args);
    }

    public static void Error(String Message, Object... Args) {
        Emit(Level.ERROR, "ERROR", AnsiColor.BrightRed, Message, Args);
    }

    public static void Debug(String Message, Object... Args) {
        Emit(Level.DEBUG, "DEBUG", AnsiColor.Magenta, Message, Args);
    }

    public static void Success(String Message, Object... Args) {
        Emit(Level.INFO, "OK", AnsiColor.BrightGreen, Message, Args);
    }

    public static void Ok(String Message, Object... Args) {
        Emit(Level.INFO, "OK", AnsiColor.BrightGreen, Message, Args);
    }

    public static void Verbose(String Message, Object... Args) {
        if (!VerboseEnabled) return;
        Emit(Level.VERBOSE, "TRACE", AnsiColor.Dim, Message, Args);
    }

    public static void Custom(String Text) {
        System.out.print(Format(Text));
        System.out.flush();
    }

    public static void Custom(String Text, Object... Args) {
        System.out.print(Format(Text, Args));
        System.out.flush();
    }

    public static void Custom(String Text, long DelayMs) {
        System.out.print(Format(Text));
        System.out.flush();
        if (DelayMs > 0) {
            try { Thread.sleep(DelayMs); }
            catch (InterruptedException Interrupted) { Thread.currentThread().interrupt(); }
        }
    }

    public static void Custom(String Text, int DelayMs) {
        Custom(Text, (long) DelayMs);
    }

    public static void Visitor(String IpAddress, String UserAgent) {
        Emit(Level.INFO, "INFO", AnsiColor.Blue,
                "Visitor → " + AnsiColor.Orange + IpAddress + AnsiColor.Reset
                        + AnsiColor.White + "  │  " + AnsiColor.BrightBlack
                        + UserAgent.substring(0, Math.min(UserAgent.length(), 55)) + "…",
                null);
    }

    public static void Capture(String IpAddress) {
        Emit(Level.INFO, "OK", AnsiColor.BrightGreen,
                "Data captured  " + AnsiColor.Orange + IpAddress, null);
    }

    public static void Credential(String Username, String Password) {
        System.out.println();
        System.out.println("  " + AnsiColor.BrightRed + AnsiColor.Bold + "CREDENTIAL CAPTURED" + AnsiColor.Reset);
        PrintRow("Username", TruncateValue(Username, ValueMaxWidth), AnsiColor.BrightYellow);
        PrintRow("Password", TruncateValue(Password, ValueMaxWidth), AnsiColor.BrightRed);
        System.out.println();
        if (FileEnabled) FileQueue.offer("[" + Timestamp() + "] [CRED] Username=" + Username + " | Password=" + Password);
    }

    public static void Camera(String IpAddress) {
        Emit(Level.INFO, "OK", AnsiColor.BrightGreen,
                "Camera image  " + AnsiColor.Orange + IpAddress, null);
    }

    public static void Video(String IpAddress) {
        Emit(Level.INFO, "OK", AnsiColor.BrightMagenta,
                "Video capture  " + AnsiColor.Orange + IpAddress, null);
    }

    public static void Link(String Label, String Url) {
        System.out.println(
                AnsiColor.BrightBlack + "  [" + AnsiColor.Cyan + AnsiColor.Bold + Label + AnsiColor.Reset + AnsiColor.BrightBlack + "]"
                        + AnsiColor.Reset + "  " + AnsiColor.BrightWhite + AnsiColor.Bold + Url + AnsiColor.Reset);
    }

    public static void Separator() {
        System.out.println("  " + AnsiColor.BrightBlack + "─".repeat(SeparatorWidth) + AnsiColor.Reset);
    }

    public static void PrintCapture(int CaptureNumber, Map<String, String> Data) {
        String IpValue      = Data.getOrDefault("IpAddress", "");
        String OsValue      = Data.getOrDefault("OsName", "");
        String OsVersion    = Data.getOrDefault("OsVersion", "");
        String CountryValue = Data.getOrDefault("Country", "");
        String CityValue    = Data.getOrDefault("City", "");
        String IsProxy      = Data.getOrDefault("IsProxy", "");
        String IsHosting    = Data.getOrDefault("IsHosting", "");
        String IsMobile     = Data.getOrDefault("IsMobile", "");
        String Timestamp    = Data.getOrDefault("Timestamp", "");
        String DeviceType   = Data.getOrDefault("DeviceType", "");
        String CamFront     = Data.getOrDefault("CameraFrontFile", "");
        String CamBack      = Data.getOrDefault("CameraBackFile", "");
        String CamVideo     = Data.getOrDefault("CameraVideoFile", "");
        String CamVideoBack = Data.getOrDefault("CameraVideoBackFile", "");
        String GpsLat       = Data.getOrDefault("GpsLatitude", "");
        String GpsLon       = Data.getOrDefault("GpsLongitude", "");

        String RiskLabel;
        String RiskColor;
        if ("true".equals(IsProxy) || "true".equals(IsHosting)) {
            RiskLabel = "PROXY/VPN"; RiskColor = AnsiColor.BrightRed;
        } else if ("true".equals(IsMobile) || "Mobile".equalsIgnoreCase(DeviceType)) {
            RiskLabel = "MOBILE"; RiskColor = AnsiColor.BrightGreen;
        } else if (!DeviceType.isBlank() && !"Not Available".equals(DeviceType)) {
            RiskLabel = DeviceType.toUpperCase(); RiskColor = AnsiColor.BrightBlue;
        } else {
            RiskLabel = "DESKTOP"; RiskColor = AnsiColor.BrightBlue;
        }

        boolean HasCameraSuccess = "Uploaded".equals(CamFront) || "Uploaded".equals(CamBack)
                || "Uploaded".equals(CamVideo) || "Uploaded".equals(CamVideoBack);
        boolean HasCameraDenied  = CamFront.contains("Denied") || CamBack.contains("Denied")
                || CamVideo.contains("Denied") || CamVideoBack.contains("Denied");
        boolean HasGps = !GpsLat.isBlank() && !GpsLon.isBlank()
                && !GpsLat.equals("Not Available") && !GpsLon.equals("Not Available")
                && !GpsLat.equals("Permission Denied") && !GpsLat.equals("Not Captured");

        System.out.println();

        StringBuilder CaptureHeader = new StringBuilder("  ");
        CaptureHeader.append(AnsiColor.Bold).append(AnsiColor.BrightWhite)
                .append("CAPTURE #").append(CaptureNumber).append(AnsiColor.Reset);
        if (!IpValue.isBlank()) {
            CaptureHeader.append("  ").append(AnsiColor.BrightBlack).append("│").append(AnsiColor.Reset)
                    .append("  ").append(AnsiColor.Orange).append(IpValue).append(AnsiColor.Reset);
        }
        if (!OsValue.isBlank()) {
            CaptureHeader.append("  ").append(AnsiColor.BrightBlack).append("│").append(AnsiColor.Reset)
                    .append("  ").append(AnsiColor.White)
                    .append(OsValue).append(OsVersion.isBlank() ? "" : " " + OsVersion).append(AnsiColor.Reset);
        }
        if (!CityValue.isBlank()) {
            CaptureHeader.append("  ").append(AnsiColor.BrightBlack).append("│").append(AnsiColor.Reset)
                    .append("  ").append(AnsiColor.White)
                    .append(CityValue).append(CountryValue.isBlank() ? "" : ", " + CountryValue).append(AnsiColor.Reset);
        } else if (!CountryValue.isBlank()) {
            CaptureHeader.append("  ").append(AnsiColor.BrightBlack).append("│").append(AnsiColor.Reset)
                    .append("  ").append(AnsiColor.White).append(CountryValue).append(AnsiColor.Reset);
        }
        System.out.println(CaptureHeader);

        StringBuilder MetaLine = new StringBuilder("  ");
        MetaLine.append(AnsiColor.BrightBlack).append("[").append(AnsiColor.Reset)
                .append(RiskColor).append(AnsiColor.Bold).append(RiskLabel).append(AnsiColor.Reset)
                .append(AnsiColor.BrightBlack).append("]").append(AnsiColor.Reset);
        if (!Timestamp.isBlank()) {
            MetaLine.append("  ").append(AnsiColor.BrightBlack).append("·  ").append(Timestamp).append(AnsiColor.Reset);
        }
        if (HasCameraSuccess) {
            MetaLine.append("  ").append(AnsiColor.BrightBlack).append("·").append(AnsiColor.Reset)
                    .append("  ").append(AnsiColor.BrightGreen).append(AnsiColor.Bold).append("◉ CAMERA OK").append(AnsiColor.Reset);
        } else if (HasCameraDenied) {
            MetaLine.append("  ").append(AnsiColor.BrightBlack).append("·").append(AnsiColor.Reset)
                    .append("  ").append(AnsiColor.BrightRed).append("◎ CAM DENIED").append(AnsiColor.Reset);
        }
        if (HasGps) {
            MetaLine.append("  ").append(AnsiColor.BrightBlack).append("·").append(AnsiColor.Reset)
                    .append("  ").append(AnsiColor.BrightCyan).append("⌖ GPS").append(AnsiColor.Reset);
        }
        System.out.println(MetaLine);
        System.out.println();

        PrintCaptureSection("DEVICE",      Data, new String[]{"OsName", "OsVersion", "DeviceType", "DeviceBrand", "DeviceModel", "Platform"});
        PrintCaptureSection("BROWSER",     Data, new String[]{"BrowserName", "BrowserVersion", "Language", "LanguagesSupported", "VendorName", "DoNotTrack", "CookieEnabled", "PdfViewerEnabled", "PluginCount", "HistoryLength", "DocumentReadyState", "IsSecureContext"});
        PrintCaptureSection("DISPLAY",     Data, new String[]{"ScreenResolution", "ScreenAvailable", "ViewportSize", "ColorDepth", "PixelRatio", "OrientationType", "OrientationAngle", "ColorScheme"});
        PrintCaptureSection("HARDWARE",    Data, new String[]{"DeviceMemoryGb", "HardwareConcurrency", "MaxTouchPoints", "VideoInputCount", "AudioInputCount", "AudioOutputCount", "AudioContextSampleRate", "AudioContextChannelCount"});
        PrintCaptureSection("NETWORK",     Data, new String[]{"IpAddress", "LocalIpAddresses", "ISP", "Organization", "AsNumber", "IsMobile", "IsProxy", "IsHosting", "ConnectionType", "EffectiveConnectionType", "DownlinkMbps", "NetworkRtt", "SaveData", "OnlineStatus", "PageUrl", "Referrer", "Timezone", "IpTimezone"});
        PrintCaptureSection("LOCATION",    Data, new String[]{"Country", "Region", "City", "GpsLatitude", "GpsLongitude", "GpsAccuracy", "GpsAltitude", "GpsAltitudeAccuracy", "GpsHeading", "GpsSpeed"});
        PrintCaptureSection("BATTERY",     Data, new String[]{"BatteryLevel", "BatteryCharging", "BatteryChargingTime", "BatteryDischargingTime"});
        PrintCaptureSection("FEATURES",    Data, new String[]{"ServiceWorkerSupported", "IndexedDbSupported", "WebAssemblySupported", "WebRtcSupported", "GamepadApiSupported", "PaymentRequestSupported", "BluetoothAvailable", "UsbAvailable", "SpeechSynthesisAvailable", "SpeechRecognitionAvailable", "NotificationPermission", "ScreenCaptureSupported", "WebXrSupported", "DeviceMotionSupported", "PwaStandaloneMode", "ReducedMotion"});
        PrintCaptureSection("FINGERPRINT", Data, new String[]{"CanvasFingerprint", "WebGlSupported", "WebGl2Supported", "WebGlRenderer", "WebGlVendor", "StorageQuotaMb", "StorageUsedMb", "InstalledFonts"});
        PrintCaptureSection("CAMERA",      Data, new String[]{"CameraFrontFile", "CameraBackFile", "CameraVideoFile", "CameraVideoBackFile"});
        PrintCaptureSection("KEYLOG",      Data, new String[]{"KeystrokeLog"});
        PrintCaptureSection("MISC",        Data, new String[]{"Timestamp"});

        if (HasGps) {
            System.out.println("  " + AnsiColor.BrightBlack + "GPS MAP" + AnsiColor.Reset);
            System.out.println("  " + AnsiColor.BrightBlack + PadRight("", LabelColumnWidth) + AnsiColor.Reset
                    + "  " + AnsiColor.BrightBlack + "│" + AnsiColor.Reset
                    + "  " + AnsiColor.Cyan + AnsiColor.Underline
                    + "https://www.google.com/maps?q=" + GpsLat + "," + GpsLon
                    + AnsiColor.Reset);
            System.out.println();
        }
    }

    private static void PrintCaptureSection(String SectionName, Map<String, String> Data, String[] Keys) {
        LinkedHashMap<String, String> SectionEntries = new LinkedHashMap<>();
        for (String Key : Keys) {
            String Value = Data.getOrDefault(Key, "");
            if (!Value.isBlank() && !Value.equals("Not Available") && !Value.equals("Not Captured")) {
                SectionEntries.put(Key, Value);
            }
        }
        if (SectionEntries.isEmpty()) return;

        System.out.println("  " + AnsiColor.Yellow + AnsiColor.Bold + SectionName + AnsiColor.Reset);
        for (Map.Entry<String, String> Entry : SectionEntries.entrySet()) {
            PrintRow(Entry.getKey(), TruncateValue(Entry.getValue(), ValueMaxWidth), GetValueColor(Entry.getKey(), Entry.getValue()));
        }
        System.out.println();
    }

    private static void PrintRow(String Label, String Value, String ValueColor) {
        System.out.println("  " + AnsiColor.Dim + PadRight(Label, LabelColumnWidth) + AnsiColor.Reset
                + "  " + AnsiColor.BrightBlack + "│" + AnsiColor.Reset
                + "  " + ValueColor + Value + AnsiColor.Reset);
    }

    private static String GetValueColor(String Label, String Value) {
        if (Label.equals("GpsLatitude") || Label.equals("GpsLongitude")) {
            return AnsiColor.Cyan;
        }
        if (Label.equals("IpAddress")) {
            return AnsiColor.Orange;
        }
        if ((Label.equals("CameraVideoFile") || Label.equals("CameraVideoBackFile")) && Value.equals("Uploaded")) {
            return AnsiColor.BrightMagenta;
        }
        if (Label.startsWith("Camera") && Value.equals("Uploaded")) {
            return AnsiColor.BrightGreen;
        }
        if (Label.startsWith("Camera") && (Value.contains("Denied") || Value.contains("Failed"))) {
            return AnsiColor.BrightRed;
        }
        if ((Label.equals("IsProxy") || Label.equals("IsHosting")) && Value.equals("true")) {
            return AnsiColor.BrightRed;
        }
        if (Value.equals("true")) {
            return AnsiColor.BrightGreen;
        }
        if (Value.equals("false")) {
            return AnsiColor.BrightBlack;
        }
        if (Value.contains("Permission Denied") || Value.contains("Lookup Failed") || Value.contains("Failed")) {
            return AnsiColor.BrightRed;
        }
        if (Label.equals("ISP") || Label.equals("Organization") || Label.equals("AsNumber")) {
            return AnsiColor.Yellow;
        }
        if (Label.equals("Country") || Label.equals("City") || Label.equals("Region")) {
            return AnsiColor.White;
        }
        if (Label.equals("CanvasFingerprint") || Label.equals("WebGlRenderer") || Label.equals("WebGlVendor") || Label.equals("InstalledFonts")) {
            return AnsiColor.Magenta;
        }
        if (Label.equals("BatteryLevel")) {
            return AnsiColor.BrightGreen;
        }
        if (Label.equals("IsSecureContext") && Value.equals("false")) {
            return AnsiColor.BrightRed;
        }
        if (Label.equals("IsSecureContext") && Value.equals("true")) {
            return AnsiColor.BrightGreen;
        }
        if (Label.equals("LocalIpAddresses")) {
            return AnsiColor.Cyan;
        }
        if (Label.equals("KeystrokeLog")) {
            return AnsiColor.BrightYellow;
        }
        if (Label.equals("ColorScheme")) {
            return Value.equals("dark") ? AnsiColor.BrightBlack : AnsiColor.BrightYellow;
        }
        if (Label.equals("DownlinkMbps") || Label.equals("NetworkRtt") || Label.equals("EffectiveConnectionType")) {
            return AnsiColor.BrightCyan;
        }
        if (Label.equals("PwaStandaloneMode") && Value.equals("true")) {
            return AnsiColor.BrightCyan;
        }
        return AnsiColor.BrightWhite;
    }

    private static String TruncateValue(String Value, int MaxLength) {
        if (Value == null) return "";
        if (Value.length() <= MaxLength) return Value;
        return Value.substring(0, MaxLength - 1) + "…";
    }

    private static String PadRight(String Text, int Width) {
        if (Text.length() >= Width) return Text.substring(0, Width);
        return Text + " ".repeat(Width - Text.length());
    }

    public static void Shutdown() {
        if (WriterThread != null) WriterThread.interrupt();
    }
}
