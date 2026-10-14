package com.acme.finance.revrec.performanceobligation.milestone;

public final class GlobalPerformanceObligationWindows {
    private GlobalPerformanceObligationWindows() {}

    /** Starts a global performance obligation window in status created. */
    public static GlobalPerformanceObligationWindow newGlobalPerformanceObligationWindow(String code, String name) {
        return new GlobalPerformanceObligationWindow(
                code,
                name,
                0,
                0,
                "",
                "",
                0,
                0,
                GlobalPerformanceObligationWindowStatus.CREATED);
    }
}
