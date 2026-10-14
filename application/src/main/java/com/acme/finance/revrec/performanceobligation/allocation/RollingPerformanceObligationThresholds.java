package com.acme.finance.revrec.performanceobligation.allocation;

public final class RollingPerformanceObligationThresholds {
    private RollingPerformanceObligationThresholds() {}

    /** Starts a rolling performance obligation threshold in status created. */
    public static RollingPerformanceObligationThreshold newRollingPerformanceObligationThreshold(String code, String label) {
        return new RollingPerformanceObligationThreshold(
                code,
                label,
                false,
                0.0,
                false,
                0,
                0.0,
                0.0,
                "",
                0,
                0.0,
                RollingPerformanceObligationThresholdStatus.CREATED);
    }
}
