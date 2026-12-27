package com.metaphish.util;

public final class TerminalOutput {

    private TerminalOutput() {}

    public static void Banner() {
        String Banner = "                                                                ▪                            ▪         \n"
                        + "     ▪▪▪▪︎▪︎        ▪▪▪▪                                        ▪▪▪︎          ▪               ▪▪▪         \n"
                        + "  ▪▪▪▪▪▪▪▪       ▪▪▪                                          ▪▪▪︎         ▪▪▪              ▪▪▪         \n"
                        + "  ▪︎    ▪▪▪       ▪▪▪              ▪▪                          ▪▪▪︎         ▪▪               ▪▪▪         \n"
                        + "       ▪▪▪       ▪▪▪             ▪▪▪                          ▪▪▪︎                          ▪▪▪         \n"
                        + "       ▪▪▪       ▪▪▪             ▪▪▪                    ▪     ▪▪▪︎                          ▪▪▪         \n"
                        + "       ▪▪▪       ▪▪▪      ▪▪▪   ▪▪▪▪▪▪▪   ▪▪▪▪▪   ▪▪▪  ▪▪▪    ▪▪▪︎  ▪▪▪   ▪▪▪      ▪▪▪▪▪▪▪  ▪▪▪  ▪▪▪    \n"
                        + "      ▪▪▪︎▪▪     ▪︎▪▪▪    ▪▪ ▪▪▪   ▪▪▪▪    ▪  ▪▪▪▪  ▪▪▪▪▪▪▪▪▪   ▪▪▪︎▪▪▪▪▪▪  ▪▪▪▪    ▪▪▪︎▪▪▪▪   ▪▪▪▪▪▪▪▪▪   \n"
                        + "     ▪▪▪▪︎▪︎▪▪   ▪ ▪▪▪   ▪▪▪  ▪▪▪  ▪▪▪     ▪   ▪▪▪   ▪▪▪  ▪▪▪▪  ▪▪▪︎▪  ▪▪▪   ▪▪▪   ▪▪▪   ▪    ▪▪▪▪  ▪▪▪   \n"
                        + "    ▪▪▪▪  ▪▪▪ ▪  ▪▪▪   ▪▪▪  ▪▪▪  ▪▪▪     ▪   ▪▪▪   ▪▪▪   ▪▪▪  ▪▪▪︎   ▪▪▪   ▪▪▪   ▪▪▪        ▪▪▪   ▪▪▪   \n"
                        + "   ▪▪▪▪︎▪︎   ▪▪▪   ▪▪▪   ▪▪▪   ▪   ▪▪▪      ▪  ▪▪▪   ▪▪▪   ▪▪▪  ▪▪▪︎   ▪▪▪   ▪▪▪   ▪▪▪  ▪▪    ▪▪▪   ▪▪▪   \n"
                        + "     ▪▪▪    ▪︎▪   ▪▪▪   ▪▪▪  ▪    ▪▪▪     ▪▪ ▪▪▪▪   ▪▪▪   ▪▪▪  ▪▪▪︎   ▪▪▪   ▪▪▪   ▪▪▪▪▪▪▪    ▪▪▪   ▪▪▪   \n"
                        + "      ▪▪    ▪▪   ▪▪▪   ▪▪▪▪▪     ▪▪▪    ▪▪   ▪▪▪   ▪▪▪   ▪▪▪  ▪▪▪︎   ▪▪▪   ▪▪▪    ▪▪▪︎▪︎▪▪▪   ▪▪▪   ▪▪▪   \n"
                        + "      ▪▪    ▪▪   ▪▪▪   ▪▪▪       ▪▪▪    ▪▪   ▪▪▪   ▪▪▪   ▪▪▪  ▪▪▪︎   ▪▪▪   ▪▪▪    ▪︎▪   ▪▪▪︎  ▪▪▪   ▪▪▪   \n"
                        + "      ▪▪︎    ▪▪   ▪▪▪   ▪▪▪       ▪▪▪   ▪▪▪   ▪▪▪   ▪▪▪   ▪▪▪  ▪▪▪︎   ▪▪▪   ▪▪▪         ▪▪▪︎  ▪▪▪   ▪▪▪   \n"
                        + "      ▪︎▪︎    ▪    ▪▪▪   ▪▪▪▪      ▪▪▪    ▪▪▪  ▪▪▪   ▪▪▪   ▪▪▪︎  ▪▪▪︎   ▪▪▪   ▪▪▪    ▪    ▪▪▪︎  ▪▪▪   ▪▪▪   \n"
                        + "    ▪▪▪▪▪︎   ▪    ▪▪▪▪  ▪▪▪▪▪▪▪   ▪▪▪▪▪  ▪▪▪▪▪▪▪▪▪ ▪▪▪▪▪▪▪▪▪︎  ▪▪▪▪︎   ▪▪▪  ▪▪▪▪▪  ▪▪▪▪▪▪▪▪︎  ▪︎▪▪▪   ▪▪▪   \n"
                        + "  ▪▪▪▪▪▪︎▪︎        ▪▪▪▪▪   ▪▪▪▪     ▪▪▪▪  ▪▪▪   ▪▪▪  ▪▪▪▪▪▪     ▪▪▪︎   ▪▪▪   ▪▪▪  ▪︎▪▪▪▪▪▪︎     ▪︎▪▪   ▪▪▪   \n"
                        + "                                                   ▪▪▪         ▪▪︎   ▪▪                      ▪︎▪   ▪▪    \n"
                        + "                                                   ▪▪▪          ▪︎   ▪                        ▪︎   ▪     \n"
                        + "                                                ▪︎  ▪▪▪             ▪                            ▪      \n"
                        + "                                                  ▪︎▪▪                                                  \n"
                        + "                                                   •                                                   \n"
                        + "                             Device Profiling - Camera Hacking - Phishing Attack                         ";
        System.out.println(AnsiColor.Colorize(Banner, AnsiColor.Red));
        System.out.println(AnsiColor.Colorize("  Author      :   MatrixTM26", AnsiColor.BrightWhite));
        System.out.println(AnsiColor.Colorize("  GitHub      :   https://github.com/MatrixTM26/Metaphish", AnsiColor.BrightWhite));
        System.out.println(AnsiColor.Colorize("  Instagram   :   https://www.instagram.com/matrix.tm26", AnsiColor.BrightBlack));
        System.out.println();
    }
}
