package com.acme.finance.revrec.performanceobligation.adjustment;

public final class PerformanceObligationTargets {
    private PerformanceObligationTargets() {}

    /** Starts a performance obligation target in status requested. */
    public static PerformanceObligationTarget newPerformanceObligationTarget(String code, String name) {
        return new PerformanceObligationTarget(
                code,
                name,
                "",
                "",
                0.0,
                "",
                0,
                "",
                0,
                PerformanceObligationTargetStatus.REQUESTED);
    }
}
