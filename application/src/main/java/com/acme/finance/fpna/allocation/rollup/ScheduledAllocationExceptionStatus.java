package com.acme.finance.fpna.allocation.rollup;

/** Where a scheduled allocation exception is in its life cycle. */
public enum ScheduledAllocationExceptionStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ScheduledAllocationExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
