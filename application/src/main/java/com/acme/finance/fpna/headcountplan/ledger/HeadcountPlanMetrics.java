package com.acme.finance.fpna.headcountplan.ledger;

public final class HeadcountPlanMetrics {
    private HeadcountPlanMetrics() {}

    /** Starts a headcount plan metric in status planned. */
    public static HeadcountPlanMetric newHeadcountPlanMetric(String code, String title) {
        return new HeadcountPlanMetric(
                code,
                title,
                0,
                false,
                "",
                0.0,
                0.0,
                "",
                0,
                false,
                HeadcountPlanMetricStatus.PLANNED);
    }
}
