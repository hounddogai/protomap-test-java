package com.acme.finance.investor.allocation.pendingallocationadjustment;

/** Where a capped allocation adjustment is in its life cycle. */
public enum CappedAllocationAdjustmentStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CappedAllocationAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
