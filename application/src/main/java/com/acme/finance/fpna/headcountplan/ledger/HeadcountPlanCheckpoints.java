package com.acme.finance.fpna.headcountplan.ledger;

public final class HeadcountPlanCheckpoints {
    private HeadcountPlanCheckpoints() {}

    /** Starts a headcount plan checkpoint in status draft. */
    public static HeadcountPlanCheckpoint newHeadcountPlanCheckpoint(String code, String name) {
        return new HeadcountPlanCheckpoint(code, name, 0.0, 0, "", "", HeadcountPlanCheckpointStatus.DRAFT);
    }
}
