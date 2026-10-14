package com.acme.finance.fpna.headcountplan.metric;

import java.util.ArrayList;

public final class PendingHeadcountPlanMetrics {
    private PendingHeadcountPlanMetrics() {}

    /** Starts a pending headcount plan metric in status proposed. */
    public static PendingHeadcountPlanMetric newPendingHeadcountPlanMetric(String code, String name) {
        return new PendingHeadcountPlanMetric(
                code,
                name,
                new ArrayList<>(),
                "",
                "",
                "",
                "",
                0,
                PendingHeadcountPlanMetricStatus.PROPOSED);
    }
}
