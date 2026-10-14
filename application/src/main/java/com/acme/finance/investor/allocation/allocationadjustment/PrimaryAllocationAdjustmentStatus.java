package com.acme.finance.investor.allocation.allocationadjustment;

/** Where a primary allocation adjustment is in its life cycle. */
public enum PrimaryAllocationAdjustmentStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PrimaryAllocationAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
