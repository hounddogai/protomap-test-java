package com.acme.finance.investor.allocation.proposal;

/** Where a allocation checkpoint is in its life cycle. */
public enum AllocationCheckpointStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    AllocationCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
