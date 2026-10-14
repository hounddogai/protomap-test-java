package com.acme.finance.fpna.planversion.versionthreshold;

public final class PlanVersionProfiles {
    private PlanVersionProfiles() {}

    /** Starts a plan version profile in status draft. */
    public static PlanVersionProfile newPlanVersionProfile(String code, String title) {
        return new PlanVersionProfile(code, title, false, "", 0.0, 0.0, PlanVersionProfileStatus.DRAFT);
    }
}
