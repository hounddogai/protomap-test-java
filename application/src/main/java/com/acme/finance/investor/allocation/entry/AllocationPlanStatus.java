package com.acme.finance.investor.allocation.entry;

/** Where a allocation plan is in its life cycle. */
public enum AllocationPlanStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AllocationPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
