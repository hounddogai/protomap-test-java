package com.acme.finance.fpna.allocation.allocationslot;

/** Where a fallback allocation override is in its life cycle. */
public enum FallbackAllocationOverrideStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    FallbackAllocationOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
