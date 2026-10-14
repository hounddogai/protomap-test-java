package com.acme.finance.fpna.planversion.threshold;

public final class PlanVersionThresholds {
    private PlanVersionThresholds() {}

    /** Starts a plan version threshold in status draft. */
    public static PlanVersionThreshold newPlanVersionThreshold(String code, String name) {
        return new PlanVersionThreshold(code, name, "", 0, "", 0.0, 0.0, PlanVersionThresholdStatus.DRAFT);
    }
}
