package com.acme.finance.closeops.elimination.entry;

public final class CappedEliminationCheckpoints {
    private CappedEliminationCheckpoints() {}

    /** Starts a capped elimination checkpoint in status created. */
    public static CappedEliminationCheckpoint newCappedEliminationCheckpoint(String code, String label) {
        return new CappedEliminationCheckpoint(code, label, "", "", 0.0, "", CappedEliminationCheckpointStatus.CREATED);
    }
}
