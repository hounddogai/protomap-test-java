package com.acme.finance.fpna.planversion.allocation;

public final class WeightedPlanVersionTiers {
    private WeightedPlanVersionTiers() {}

    /** Starts a weighted plan version tier in status open. */
    public static WeightedPlanVersionTier newWeightedPlanVersionTier(String code, String title) {
        return new WeightedPlanVersionTier(code, title, "", 0.0, 0, WeightedPlanVersionTierStatus.OPEN);
    }
}
