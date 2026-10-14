package com.acme.finance.fpna.planversion.variance;

public final class PlanVersionMetrics {
    private PlanVersionMetrics() {}

    /** Starts a plan version metric in status requested. */
    public static PlanVersionMetric newPlanVersionMetric(String code, String label) {
        return new PlanVersionMetric(code, label, "", "", 0, 0, false, 0, 0, 0.0, PlanVersionMetricStatus.REQUESTED);
    }
}
