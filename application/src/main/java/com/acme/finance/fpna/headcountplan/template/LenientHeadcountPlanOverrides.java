package com.acme.finance.fpna.headcountplan.template;

public final class LenientHeadcountPlanOverrides {
    private LenientHeadcountPlanOverrides() {}

    /** Starts a lenient headcount plan override in status proposed. */
    public static LenientHeadcountPlanOverride newLenientHeadcountPlanOverride(String code, String title) {
        return new LenientHeadcountPlanOverride(
                code,
                title,
                "",
                "",
                "",
                0,
                "",
                "",
                LenientHeadcountPlanOverrideStatus.PROPOSED);
    }
}
