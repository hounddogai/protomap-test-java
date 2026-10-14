package com.acme.finance.fpna.allocation.bundle;

/** Where a batched allocation entry is in its life cycle. */
public enum BatchedAllocationEntryStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    BatchedAllocationEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
