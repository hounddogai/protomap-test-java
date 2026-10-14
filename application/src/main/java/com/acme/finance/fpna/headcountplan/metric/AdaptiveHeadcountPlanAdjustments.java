package com.acme.finance.fpna.headcountplan.metric;

public final class AdaptiveHeadcountPlanAdjustments {
    private AdaptiveHeadcountPlanAdjustments() {}

    /** Starts a adaptive headcount plan adjustment in status open. */
    public static AdaptiveHeadcountPlanAdjustment newAdaptiveHeadcountPlanAdjustment(String code, String name) {
        return new AdaptiveHeadcountPlanAdjustment(code, name, "", 0.0, 0, AdaptiveHeadcountPlanAdjustmentStatus.OPEN);
    }
}
