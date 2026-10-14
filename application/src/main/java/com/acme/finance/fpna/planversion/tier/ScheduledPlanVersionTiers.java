package com.acme.finance.fpna.planversion.tier;

public final class ScheduledPlanVersionTiers {
    private ScheduledPlanVersionTiers() {}

    /** Starts a scheduled plan version tier in status new. */
    public static ScheduledPlanVersionTier newScheduledPlanVersionTier(String code, String name) {
        return new ScheduledPlanVersionTier(code, name, 0, "", 0, 0, ScheduledPlanVersionTierStatus.NEW);
    }
}
