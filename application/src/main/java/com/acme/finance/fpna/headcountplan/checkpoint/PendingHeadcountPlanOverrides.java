package com.acme.finance.fpna.headcountplan.checkpoint;

public final class PendingHeadcountPlanOverrides {
    private PendingHeadcountPlanOverrides() {}

    /** Starts a pending headcount plan override in status requested. */
    public static PendingHeadcountPlanOverride newPendingHeadcountPlanOverride(String code, String label) {
        return new PendingHeadcountPlanOverride(
                code,
                label,
                "",
                "",
                false,
                "",
                0.0,
                PendingHeadcountPlanOverrideStatus.REQUESTED);
    }
}
