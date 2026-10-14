package com.acme.finance.fpna.allocation.allocationslot;

/** Where a capped allocation threshold is in its life cycle. */
public enum CappedAllocationThresholdStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    CappedAllocationThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
