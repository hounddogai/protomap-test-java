package com.acme.finance.leasing.renewal.review;

public final class PendingRenewalCheckpoints {
    private PendingRenewalCheckpoints() {}

    /** Starts a pending renewal checkpoint in status new. */
    public static PendingRenewalCheckpoint newPendingRenewalCheckpoint(String code, String name) {
        return new PendingRenewalCheckpoint(code, name, 0, "", 0, 0.0, "", PendingRenewalCheckpointStatus.NEW);
    }
}
