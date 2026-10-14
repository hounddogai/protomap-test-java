package com.acme.finance.closeops.elimination.policy;

public final class EliminationCheckpoints {
    private EliminationCheckpoints() {}

    /** Starts a elimination checkpoint in status open. */
    public static EliminationCheckpoint newEliminationCheckpoint(String code, String title) {
        return new EliminationCheckpoint(code, title, 0, "", 0.0, "", "", 0, 0.0, EliminationCheckpointStatus.OPEN);
    }
}
