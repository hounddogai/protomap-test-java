package com.acme.finance.regreport.filing.snapshot;

public final class LenientFilingWindows {
    private LenientFilingWindows() {}

    /** Starts a lenient filing window in status proposed. */
    public static LenientFilingWindow newLenientFilingWindow(String code, String title) {
        return new LenientFilingWindow(
                code,
                title,
                "",
                "",
                0,
                0,
                0,
                "",
                0.0,
                0,
                "",
                LenientFilingWindowStatus.PROPOSED);
    }
}
