package com.metaphish.util;

public final class TerminalOutput {

    private TerminalOutput() {}

    public static void Banner() {
        String Banner =
            "                                                                ▪                            ▪         \n" +
            "     ▪▪▪▪︎▪︎        ▪▪▪▪                                        ▪▪▪︎          ▪               ▪▪▪         \n" +
            "  ▪▪▪▪▪▪▪▪       ▪▪▪                                          ▪▪▪︎         ▪▪▪              ▪▪▪         \n" +
            "  ▪︎    ▪▪▪       ▪▪▪              ▪▪                          ▪▪▪︎         ▪▪               ▪▪▪         \n" +
            "       ▪▪▪       ▪▪▪             ▪▪▪                          ▪▪▪︎                          ▪▪▪         \n" +
            "       ▪▪▪       ▪▪▪             ▪▪▪                    ▪     ▪▪▪︎                          ▪▪▪         \n" +
            "       ▪▪▪       ▪▪▪      ▪▪▪   ▪▪▪▪▪▪▪   ▪▪▪▪▪   ▪▪▪  ▪▪▪    ▪▪▪︎  ▪▪▪   ▪▪▪      ▪▪▪▪▪▪▪  ▪▪▪  ▪▪▪    \n" +
            "      ▪▪▪︎▪▪     ▪︎▪▪▪    ▪▪ ▪▪▪   ▪▪▪▪    ▪  ▪▪▪▪  ▪▪▪▪▪▪▪▪▪   ▪▪▪︎▪▪▪▪▪▪  ▪▪▪▪    ▪▪▪︎▪▪▪▪   ▪▪▪▪▪▪▪▪▪   \n" +
            "     ▪▪▪▪︎▪︎▪▪   ▪ ▪▪▪   ▪▪▪  ▪▪▪  ▪▪▪     ▪   ▪▪▪   ▪▪▪  ▪▪▪▪  ▪▪▪︎▪  ▪▪▪   ▪▪▪   ▪▪▪   ▪    ▪▪▪▪  ▪▪▪   \n" +
            "    ▪▪▪▪  ▪▪▪ ▪  ▪▪▪   ▪▪▪  ▪▪▪  ▪▪▪     ▪   ▪▪▪   ▪▪▪   ▪▪▪  ▪▪▪︎   ▪▪▪   ▪▪▪   ▪▪▪        ▪▪▪   ▪▪▪   \n" +
            "   ▪▪▪▪︎▪︎   ▪▪▪   ▪▪▪   ▪▪▪   ▪   ▪▪▪      ▪  ▪▪▪   ▪▪▪   ▪▪▪  ▪▪▪︎   ▪▪▪   ▪▪▪   ▪▪▪  ▪▪    ▪▪▪   ▪▪▪   \n" +
            "     ▪▪▪    ▪︎▪   ▪▪▪   ▪▪▪  ▪    ▪▪▪     ▪▪ ▪▪▪▪   ▪▪▪   ▪▪▪  ▪▪▪︎   ▪▪▪   ▪▪▪   ▪▪▪▪▪▪▪    ▪▪▪   ▪▪▪   \n" +
            "      ▪▪    ▪▪   ▪▪▪   ▪▪▪▪▪     ▪▪▪    ▪▪   ▪▪▪   ▪▪▪   ▪▪▪  ▪▪▪︎   ▪▪▪   ▪▪▪    ▪▪▪︎▪︎▪▪▪   ▪▪▪   ▪▪▪   \n" +
            "      ▪▪    ▪▪   ▪▪▪   ▪▪▪       ▪▪▪    ▪▪   ▪▪▪   ▪▪▪   ▪▪▪  ▪▪▪︎   ▪▪▪   ▪▪▪    ▪︎▪   ▪▪▪︎  ▪▪▪   ▪▪▪   \n" +
            "      ▪▪︎    ▪▪   ▪▪▪   ▪▪▪       ▪▪▪   ▪▪▪   ▪▪▪   ▪▪▪   ▪▪▪  ▪▪▪︎   ▪▪▪   ▪▪▪         ▪▪▪︎  ▪▪▪   ▪▪▪   \n" +
            "      ▪︎▪︎    ▪    ▪▪▪   ▪▪▪▪      ▪▪▪    ▪▪▪  ▪▪▪   ▪▪▪   ▪▪▪︎  ▪▪▪︎   ▪▪▪   ▪▪▪    ▪    ▪▪▪︎  ▪▪▪   ▪▪▪   \n" +
            "    ▪▪▪▪▪︎   ▪    ▪▪▪▪  ▪▪▪▪▪▪▪   ▪▪▪▪▪  ▪▪▪▪▪▪▪▪▪ ▪▪▪▪▪▪▪▪▪︎  ▪▪▪▪︎   ▪▪▪  ▪▪▪▪▪  ▪▪▪▪▪▪▪▪︎  ▪︎▪▪▪   ▪▪▪   \n" +
            "  ▪▪▪▪▪▪︎▪︎        ▪▪▪▪▪   ▪▪▪▪     ▪▪▪▪  ▪▪▪   ▪▪▪  ▪▪▪▪▪▪     ▪▪▪︎   ▪▪▪   ▪▪▪  ▪︎▪▪▪▪▪▪︎     ▪︎▪▪   ▪▪▪   \n" +
            "                                                   ▪▪▪         ▪▪︎   ▪▪                      ▪︎▪   ▪▪    \n" +
            "                                                   ▪▪▪          ▪︎   ▪                        ▪︎   ▪     \n" +
            "                                                ▪︎  ▪▪▪             ▪                            ▪      \n" +
            "                                                  ▪︎▪▪                                                  \n" +
            "                                                   •                                                     " ;
        System.out.println(AnsiColor.Colorize(Banner, AnsiColor.Red));
        System.out.println(AnsiColor.Colorize("  Author : MatrixTM26", AnsiColor.BrightWhite));
	System.out.println(AnsiColor.Colorize("  GitHub : https://github.com/MatrixTM26/Metaphish", AnsiColor.BrightWhite));
        System.out.println(AnsiColor.Colorize("  Red Team · Device Profiling · Camera Capture · Video Capture", AnsiColor.BrightBlack));
        System.out.println();
    }
}
