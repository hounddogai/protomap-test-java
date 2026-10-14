package com.acme.finance.investor.allocation.allocationassignment;

/** Where a global allocation entry is in its life cycle. */
public enum GlobalAllocationEntryStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    GlobalAllocationEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
