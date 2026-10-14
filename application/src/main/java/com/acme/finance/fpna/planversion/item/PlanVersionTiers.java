package com.acme.finance.fpna.planversion.item;

public final class PlanVersionTiers {
    private PlanVersionTiers() {}

    /** Starts a plan version tier in status idle. */
    public static PlanVersionTier newPlanVersionTier(String code, String label) {
        return new PlanVersionTier(code, label, false, 0, 0.0, "", 0.0, 0, 0, "", 0, PlanVersionTierStatus.IDLE);
    }
}
