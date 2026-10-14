package com.acme.finance.revrec.deferral.summary;

public final class DeferralCheckpoints {
    private DeferralCheckpoints() {}

    /** Starts a deferral checkpoint in status planned. */
    public static DeferralCheckpoint newDeferralCheckpoint(String code, String name) {
        return new DeferralCheckpoint(code, name, 0, "", "", 0.0, "", DeferralCheckpointStatus.PLANNED);
    }
}
