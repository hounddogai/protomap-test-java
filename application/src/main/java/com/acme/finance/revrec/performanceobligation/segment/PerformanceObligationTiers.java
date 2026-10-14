package com.acme.finance.revrec.performanceobligation.segment;

public final class PerformanceObligationTiers {
    private PerformanceObligationTiers() {}

    /** Starts a performance obligation tier in status open. */
    public static PerformanceObligationTier newPerformanceObligationTier(String code, String name) {
        return new PerformanceObligationTier(
                code,
                name,
                false,
                "",
                "",
                "",
                "",
                0.0,
                0,
                0,
                PerformanceObligationTierStatus.OPEN);
    }
}
