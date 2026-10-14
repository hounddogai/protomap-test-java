package com.acme.finance.revrec.performanceobligation.template;

public final class PerformanceObligationOverrides {
    private PerformanceObligationOverrides() {}

    /** Starts a performance obligation override in status open. */
    public static PerformanceObligationOverride newPerformanceObligationOverride(String code, String name) {
        return new PerformanceObligationOverride(
                code,
                name,
                0.0,
                "",
                0.0,
                "",
                0.0,
                "",
                false,
                "",
                PerformanceObligationOverrideStatus.OPEN);
    }
}
