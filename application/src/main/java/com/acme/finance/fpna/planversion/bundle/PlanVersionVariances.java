package com.acme.finance.fpna.planversion.bundle;

public final class PlanVersionVariances {
    private PlanVersionVariances() {}

    /** Starts a plan version variance in status new. */
    public static PlanVersionVariance newPlanVersionVariance(String code, String title) {
        return new PlanVersionVariance(code, title, "", "", false, "", "", 0.0, 0.0, PlanVersionVarianceStatus.NEW);
    }
}
