package com.acme.finance.fpna.planversion.slot;

public final class LenientPlanVersionAdjustments {
    private LenientPlanVersionAdjustments() {}

    /** Starts a lenient plan version adjustment in status new. */
    public static LenientPlanVersionAdjustment newLenientPlanVersionAdjustment(String code, String name) {
        return new LenientPlanVersionAdjustment(
                code,
                name,
                "",
                "",
                0.0,
                "",
                0.0,
                "",
                0,
                LenientPlanVersionAdjustmentStatus.NEW);
    }
}
