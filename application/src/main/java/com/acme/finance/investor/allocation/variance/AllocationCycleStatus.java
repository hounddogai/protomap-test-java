package com.acme.finance.investor.allocation.variance;

/** Where a allocation cycle is in its life cycle. */
public enum AllocationCycleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AllocationCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
