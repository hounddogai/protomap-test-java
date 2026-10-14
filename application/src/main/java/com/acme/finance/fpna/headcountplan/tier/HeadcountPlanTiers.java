package com.acme.finance.fpna.headcountplan.tier;

public final class HeadcountPlanTiers {
    private HeadcountPlanTiers() {}

    /** Starts a headcount plan tier in status new. */
    public static HeadcountPlanTier newHeadcountPlanTier(String code, String title) {
        return new HeadcountPlanTier(code, title, 0.0, "", "", 0.0, 0.0, 0, 0.0, "", "", HeadcountPlanTierStatus.NEW);
    }
}
