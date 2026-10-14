package com.acme.finance.closeops.elimination.rule;

public final class AdaptiveEliminationCheckpoints {
    private AdaptiveEliminationCheckpoints() {}

    /** Starts a adaptive elimination checkpoint in status draft. */
    public static AdaptiveEliminationCheckpoint newAdaptiveEliminationCheckpoint(String code, String label) {
        return new AdaptiveEliminationCheckpoint(
                code,
                label,
                0.0,
                "",
                "",
                "",
                false,
                AdaptiveEliminationCheckpointStatus.DRAFT);
    }
}
