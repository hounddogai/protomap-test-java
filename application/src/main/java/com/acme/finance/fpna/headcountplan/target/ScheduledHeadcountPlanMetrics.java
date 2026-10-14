package com.acme.finance.fpna.headcountplan.target;

public final class ScheduledHeadcountPlanMetrics {
    private ScheduledHeadcountPlanMetrics() {}

    /** Starts a scheduled headcount plan metric in status idle. */
    public static ScheduledHeadcountPlanMetric newScheduledHeadcountPlanMetric(String code, String name) {
        return new ScheduledHeadcountPlanMetric(
                code,
                name,
                false,
                0,
                0.0,
                0.0,
                0,
                0.0,
                "",
                "",
                ScheduledHeadcountPlanMetricStatus.IDLE);
    }
}
