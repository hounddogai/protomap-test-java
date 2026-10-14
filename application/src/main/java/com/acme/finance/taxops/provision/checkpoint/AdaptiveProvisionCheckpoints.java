package com.acme.finance.taxops.provision.checkpoint;

public final class AdaptiveProvisionCheckpoints {
    private AdaptiveProvisionCheckpoints() {}

    /** Starts a adaptive provision checkpoint in status created. */
    public static AdaptiveProvisionCheckpoint newAdaptiveProvisionCheckpoint(String code, String name) {
        return new AdaptiveProvisionCheckpoint(code, name, 0.0, "", "", AdaptiveProvisionCheckpointStatus.CREATED);
    }
}
