package com.acme.finance.fpna.headcountplan.target;

public final class RegionalHeadcountPlanTiers {
    private RegionalHeadcountPlanTiers() {}

    /** Starts a regional headcount plan tier in status open. */
    public static RegionalHeadcountPlanTier newRegionalHeadcountPlanTier(String code, String name) {
        return new RegionalHeadcountPlanTier(code, name, "", "", "", 0, RegionalHeadcountPlanTierStatus.OPEN);
    }
}
