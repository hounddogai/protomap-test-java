package com.acme.finance.fpna.planversion.baseline;

public final class PlanVersionBaselines {
    private PlanVersionBaselines() {}

    /** Starts a plan version baseline in status draft. */
    public static PlanVersionBaseline newPlanVersionBaseline(String code, String label) {
        return new PlanVersionBaseline(code, label, "", 0.0, 0.0, "", 0.0, PlanVersionBaselineStatus.DRAFT);
    }
}
