package com.acme.finance.credit.limitbreach.checkpoint;

public final class PendingLimitBreachCheckpoints {
    private PendingLimitBreachCheckpoints() {}

    /** Starts a pending limit breach checkpoint in status draft. */
    public static PendingLimitBreachCheckpoint newPendingLimitBreachCheckpoint(String code, String label) {
        return new PendingLimitBreachCheckpoint(
                code,
                label,
                false,
                0.0,
                "",
                0,
                "",
                "",
                0,
                0,
                0,
                PendingLimitBreachCheckpointStatus.DRAFT);
    }
}
