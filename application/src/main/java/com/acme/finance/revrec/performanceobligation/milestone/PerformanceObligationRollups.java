package com.acme.finance.revrec.performanceobligation.milestone;

public final class PerformanceObligationRollups {
    private PerformanceObligationRollups() {}

    /** Starts a performance obligation rollup in status new. */
    public static PerformanceObligationRollup newPerformanceObligationRollup(String code, String title) {
        return new PerformanceObligationRollup(
                code,
                title,
                "",
                "",
                0.0,
                0.0,
                "",
                0,
                0,
                0.0,
                "",
                PerformanceObligationRollupStatus.NEW);
    }
}
