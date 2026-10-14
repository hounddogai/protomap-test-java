package com.acme.finance.taxops.filing.audit;

import java.util.HashMap;

public final class FilingWindows {
    private FilingWindows() {}

    /** Starts a filing window in status idle. */
    public static FilingWindow newFilingWindow(String code, String label) {
        return new FilingWindow(
                code,
                label,
                0.0,
                "",
                "",
                "",
                new HashMap<>(),
                "",
                0,
                0.0,
                0.0,
                FilingWindowStatus.IDLE);
    }
}
