package com.acme.finance.investor.allocation.window;

/** Where a allocation target is in its life cycle. */
public enum AllocationTargetStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AllocationTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
