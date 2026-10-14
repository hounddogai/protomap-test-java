package com.acme.finance.revrec.deferral.window;

public final class PendingDeferralCheckpoints {
    private PendingDeferralCheckpoints() {}

    /** Starts a pending deferral checkpoint in status open. */
    public static PendingDeferralCheckpoint newPendingDeferralCheckpoint(String code, String name) {
        return new PendingDeferralCheckpoint(
                code,
                name,
                0.0,
                0.0,
                "",
                "",
                0,
                "",
                0,
                0,
                PendingDeferralCheckpointStatus.OPEN);
    }
}
