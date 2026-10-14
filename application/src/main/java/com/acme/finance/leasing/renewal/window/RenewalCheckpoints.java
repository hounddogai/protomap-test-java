package com.acme.finance.leasing.renewal.window;

public final class RenewalCheckpoints {
    private RenewalCheckpoints() {}

    /** Starts a renewal checkpoint in status idle. */
    public static RenewalCheckpoint newRenewalCheckpoint(String code, String label) {
        return new RenewalCheckpoint(code, label, 0, 0.0, "", RenewalCheckpointStatus.IDLE);
    }
}
