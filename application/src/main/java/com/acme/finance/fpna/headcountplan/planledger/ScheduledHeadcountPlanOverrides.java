package com.acme.finance.fpna.headcountplan.planledger;

public final class ScheduledHeadcountPlanOverrides {
    private ScheduledHeadcountPlanOverrides() {}

    /** Starts a scheduled headcount plan override in status new. */
    public static ScheduledHeadcountPlanOverride newScheduledHeadcountPlanOverride(String code, String label) {
        return new ScheduledHeadcountPlanOverride(code, label, 0, 0, "", 0, ScheduledHeadcountPlanOverrideStatus.NEW);
    }
}
