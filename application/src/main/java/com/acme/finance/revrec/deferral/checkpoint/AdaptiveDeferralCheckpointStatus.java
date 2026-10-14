package com.acme.finance.revrec.deferral.checkpoint;

/** Where a adaptive deferral checkpoint is in its life cycle. */
public enum AdaptiveDeferralCheckpointStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AdaptiveDeferralCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
