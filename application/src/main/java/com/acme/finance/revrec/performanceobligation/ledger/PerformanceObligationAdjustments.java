package com.acme.finance.revrec.performanceobligation.ledger;

public final class PerformanceObligationAdjustments {
    private PerformanceObligationAdjustments() {}

    /** Starts a performance obligation adjustment in status created. */
    public static PerformanceObligationAdjustment newPerformanceObligationAdjustment(String code, String label) {
        return new PerformanceObligationAdjustment(
                code,
                label,
                "",
                0,
                0,
                "",
                0.0,
                PerformanceObligationAdjustmentStatus.CREATED);
    }
}
