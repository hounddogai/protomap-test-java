package com.acme.finance.leasing.lease.checkpoint;

/** Where a lease window is in its life cycle. */
public enum LeaseWindowStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    LeaseWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
