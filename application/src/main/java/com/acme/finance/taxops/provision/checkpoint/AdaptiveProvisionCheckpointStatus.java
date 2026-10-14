package com.acme.finance.taxops.provision.checkpoint;

/** Where a adaptive provision checkpoint is in its life cycle. */
public enum AdaptiveProvisionCheckpointStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AdaptiveProvisionCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
