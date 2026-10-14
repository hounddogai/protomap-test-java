package com.acme.finance.fpna.headcountplan.planbundle;

public final class PrimaryHeadcountPlanCheckpoints {
    private PrimaryHeadcountPlanCheckpoints() {}

    /** Starts a primary headcount plan checkpoint in status proposed. */
    public static PrimaryHeadcountPlanCheckpoint newPrimaryHeadcountPlanCheckpoint(String code, String title) {
        return new PrimaryHeadcountPlanCheckpoint(
                code,
                title,
                "",
                0.0,
                0.0,
                false,
                "",
                0,
                false,
                "",
                false,
                PrimaryHeadcountPlanCheckpointStatus.PROPOSED);
    }
}
