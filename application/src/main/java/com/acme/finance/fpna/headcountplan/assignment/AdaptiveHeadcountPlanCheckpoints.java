package com.acme.finance.fpna.headcountplan.assignment;

public final class AdaptiveHeadcountPlanCheckpoints {
    private AdaptiveHeadcountPlanCheckpoints() {}

    /** Starts a adaptive headcount plan checkpoint in status created. */
    public static AdaptiveHeadcountPlanCheckpoint newAdaptiveHeadcountPlanCheckpoint(String code, String title) {
        return new AdaptiveHeadcountPlanCheckpoint(
                code,
                title,
                0.0,
                0.0,
                "",
                "",
                "",
                0,
                0,
                AdaptiveHeadcountPlanCheckpointStatus.CREATED);
    }
}
