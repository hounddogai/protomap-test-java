package com.acme.finance.fpna.allocation.checkpoint;

/** Where a global allocation checkpoint is in its life cycle. */
public enum GlobalAllocationCheckpointStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    GlobalAllocationCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
