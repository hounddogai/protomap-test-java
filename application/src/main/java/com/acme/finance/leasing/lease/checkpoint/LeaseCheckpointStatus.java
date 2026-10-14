package com.acme.finance.leasing.lease.checkpoint;

/** Where a lease checkpoint is in its life cycle. */
public enum LeaseCheckpointStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    LeaseCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
