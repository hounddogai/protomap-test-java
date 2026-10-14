package com.acme.finance.fpna.allocation.variance;

/** Where a scheduled allocation digest is in its life cycle. */
public enum ScheduledAllocationDigestStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ScheduledAllocationDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
