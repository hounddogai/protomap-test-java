package com.acme.finance.taxops.provision.allocation;

public final class ProvisionCheckpoints {
    private ProvisionCheckpoints() {}

    /** Starts a provision checkpoint in status created. */
    public static ProvisionCheckpoint newProvisionCheckpoint(String code, String label) {
        return new ProvisionCheckpoint(
                code,
                label,
                0,
                0.0,
                0,
                0.0,
                0.0,
                false,
                0.0,
                "",
                ProvisionCheckpointStatus.CREATED);
    }
}
