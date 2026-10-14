package com.acme.finance.revrec.performanceobligation.window;

import java.util.HashMap;

public final class PerformanceObligationWindows {
    private PerformanceObligationWindows() {}

    /** Starts a performance obligation window in status proposed. */
    public static PerformanceObligationWindow newPerformanceObligationWindow(String code, String name) {
        return new PerformanceObligationWindow(
                code,
                name,
                0,
                0,
                "",
                "",
                0,
                "",
                new HashMap<>(),
                0,
                PerformanceObligationWindowStatus.PROPOSED);
    }
}
