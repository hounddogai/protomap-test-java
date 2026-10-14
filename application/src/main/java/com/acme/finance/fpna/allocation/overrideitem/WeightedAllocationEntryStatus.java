package com.acme.finance.fpna.allocation.overrideitem;

/** Where a weighted allocation entry is in its life cycle. */
public enum WeightedAllocationEntryStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    WeightedAllocationEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
