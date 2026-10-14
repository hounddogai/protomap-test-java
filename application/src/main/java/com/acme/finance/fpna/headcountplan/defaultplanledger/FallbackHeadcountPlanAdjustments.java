package com.acme.finance.fpna.headcountplan.defaultplanledger;

public final class FallbackHeadcountPlanAdjustments {
    private FallbackHeadcountPlanAdjustments() {}

    /** Starts a fallback headcount plan adjustment in status proposed. */
    public static FallbackHeadcountPlanAdjustment newFallbackHeadcountPlanAdjustment(String code, String name) {
        return new FallbackHeadcountPlanAdjustment(
                code,
                name,
                "",
                0.0,
                0.0,
                0.0,
                false,
                "",
                0.0,
                FallbackHeadcountPlanAdjustmentStatus.PROPOSED);
    }
}
