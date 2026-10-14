package com.acme.finance.investor.allocation.entry;

/** Where a allocation entry is in its life cycle. */
public enum AllocationEntryStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    AllocationEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
