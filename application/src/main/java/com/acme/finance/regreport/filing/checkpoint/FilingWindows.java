package com.acme.finance.regreport.filing.checkpoint;

public final class FilingWindows {
    private FilingWindows() {}

    /** Starts a filing window in status open. */
    public static FilingWindow newFilingWindow(String code, String name) {
        return new FilingWindow(code, name, "", 0.0, 0, "", 0.0, "", 0, FilingWindowStatus.OPEN);
    }
}
