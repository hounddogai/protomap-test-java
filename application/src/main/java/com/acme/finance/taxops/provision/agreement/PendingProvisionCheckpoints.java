package com.acme.finance.taxops.provision.agreement;

public final class PendingProvisionCheckpoints {
    private PendingProvisionCheckpoints() {}

    /** Starts a pending provision checkpoint in status draft. */
    public static PendingProvisionCheckpoint newPendingProvisionCheckpoint(String code, String title) {
        return new PendingProvisionCheckpoint(code, title, 0, 0.0, 0, "", "", PendingProvisionCheckpointStatus.DRAFT);
    }
}
