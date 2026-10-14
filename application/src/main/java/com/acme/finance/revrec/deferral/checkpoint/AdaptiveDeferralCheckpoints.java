package com.acme.finance.revrec.deferral.checkpoint;

public final class AdaptiveDeferralCheckpoints {
    private AdaptiveDeferralCheckpoints() {}

    /** Starts a adaptive deferral checkpoint in status created. */
    public static AdaptiveDeferralCheckpoint newAdaptiveDeferralCheckpoint(String code, String title) {
        return new AdaptiveDeferralCheckpoint(code, title, 0.0, "", "", "", AdaptiveDeferralCheckpointStatus.CREATED);
    }
}
