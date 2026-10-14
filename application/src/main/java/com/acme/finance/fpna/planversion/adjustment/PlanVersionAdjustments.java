package com.acme.finance.fpna.planversion.adjustment;

public final class PlanVersionAdjustments {
    private PlanVersionAdjustments() {}

    /** Starts a plan version adjustment in status idle. */
    public static PlanVersionAdjustment newPlanVersionAdjustment(String code, String name) {
        return new PlanVersionAdjustment(
                code,
                name,
                0.0,
                0,
                "",
                0,
                "",
                0.0,
                "",
                false,
                "",
                PlanVersionAdjustmentStatus.IDLE);
    }
}
