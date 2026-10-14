package com.acme.finance.fpna.headcountplan.metric;

public final class LegacyHeadcountPlanTiers {
    private LegacyHeadcountPlanTiers() {}

    /** Starts a legacy headcount plan tier in status proposed. */
    public static LegacyHeadcountPlanTier newLegacyHeadcountPlanTier(String code, String name) {
        return new LegacyHeadcountPlanTier(code, name, 0, 0, "", 0, "", 0, 0, LegacyHeadcountPlanTierStatus.PROPOSED);
    }
}
