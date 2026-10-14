package com.acme.finance.regreport.filing.window;

public final class ManualFilingWindows {
    private ManualFilingWindows() {}

    /** Starts a manual filing window in status new. */
    public static ManualFilingWindow newManualFilingWindow(String code, String label) {
        return new ManualFilingWindow(code, label, "", "", 0.0, "", 0, 0.0, ManualFilingWindowStatus.NEW);
    }
}
