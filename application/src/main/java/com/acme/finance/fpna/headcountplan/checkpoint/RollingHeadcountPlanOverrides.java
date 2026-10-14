package com.acme.finance.fpna.headcountplan.checkpoint;

public final class RollingHeadcountPlanOverrides {
    private RollingHeadcountPlanOverrides() {}

    /** Starts a rolling headcount plan override in status open. */
    public static RollingHeadcountPlanOverride newRollingHeadcountPlanOverride(String code, String title) {
        return new RollingHeadcountPlanOverride(
                code,
                title,
                0.0,
                0.0,
                0,
                false,
                "",
                0,
                "",
                RollingHeadcountPlanOverrideStatus.OPEN);
    }
}
