package com.acme.finance.investor.allocation.allocationwindow;

/** Where a weighted allocation estimate is in its life cycle. */
public enum WeightedAllocationEstimateStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    WeightedAllocationEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
