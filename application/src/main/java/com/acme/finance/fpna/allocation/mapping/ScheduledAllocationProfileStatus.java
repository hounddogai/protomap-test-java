package com.acme.finance.fpna.allocation.mapping;

/** Where a scheduled allocation profile is in its life cycle. */
public enum ScheduledAllocationProfileStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    ScheduledAllocationProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
