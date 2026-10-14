package com.acme.finance.revrec.performanceobligation.adjustment;

public final class ScheduledPerformanceObligationAdjustments {
    private ScheduledPerformanceObligationAdjustments() {}

    /** Starts a scheduled performance obligation adjustment in status draft. */
    public static ScheduledPerformanceObligationAdjustment newScheduledPerformanceObligationAdjustment(String code, String name) {
        return new ScheduledPerformanceObligationAdjustment(
                code,
                name,
                0,
                0.0,
                "",
                "",
                "",
                0,
                ScheduledPerformanceObligationAdjustmentStatus.DRAFT);
    }
}
