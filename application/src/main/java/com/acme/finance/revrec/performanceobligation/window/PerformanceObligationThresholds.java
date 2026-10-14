package com.acme.finance.revrec.performanceobligation.window;

public final class PerformanceObligationThresholds {
    private PerformanceObligationThresholds() {}

    /** Starts a performance obligation threshold in status draft. */
    public static PerformanceObligationThreshold newPerformanceObligationThreshold(String code, String label) {
        return new PerformanceObligationThreshold(
                code,
                label,
                "",
                0.0,
                "",
                0.0,
                "",
                0.0,
                PerformanceObligationThresholdStatus.DRAFT);
    }
}
