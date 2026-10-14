package com.acme.finance.investor.allocation.allocationitem;

/** Where a weighted allocation item is in its life cycle. */
public enum WeightedAllocationItemStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    WeightedAllocationItemStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
