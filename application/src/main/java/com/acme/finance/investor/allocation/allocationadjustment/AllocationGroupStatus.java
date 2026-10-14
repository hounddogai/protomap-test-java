package com.acme.finance.investor.allocation.allocationadjustment;

/** Where a allocation group is in its life cycle. */
public enum AllocationGroupStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AllocationGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
