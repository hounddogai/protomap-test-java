package com.acme.finance.revrec.performanceobligation.obligationcycle;

public final class CappedPerformanceObligationTiers {
    private CappedPerformanceObligationTiers() {}

    /** Starts a capped performance obligation tier in status open. */
    public static CappedPerformanceObligationTier newCappedPerformanceObligationTier(String code, String label) {
        return new CappedPerformanceObligationTier(
                code,
                label,
                0.0,
                0,
                "",
                0,
                "",
                0.0,
                "",
                0.0,
                CappedPerformanceObligationTierStatus.OPEN);
    }
}
