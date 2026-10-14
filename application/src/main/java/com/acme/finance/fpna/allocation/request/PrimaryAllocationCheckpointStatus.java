package com.acme.finance.fpna.allocation.request;

/** Where a primary allocation checkpoint is in its life cycle. */
public enum PrimaryAllocationCheckpointStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PrimaryAllocationCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
