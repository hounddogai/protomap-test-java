package com.acme.finance.fpna.headcountplan.checkpoint;

import java.util.HashMap;

public final class PendingHeadcountPlanCheckpoints {
    private PendingHeadcountPlanCheckpoints() {}

    /** Starts a pending headcount plan checkpoint in status draft. */
    public static PendingHeadcountPlanCheckpoint newPendingHeadcountPlanCheckpoint(String code, String title) {
        return new PendingHeadcountPlanCheckpoint(
                code,
                title,
                0,
                new HashMap<>(),
                0,
                "",
                0.0,
                PendingHeadcountPlanCheckpointStatus.DRAFT);
    }
}
