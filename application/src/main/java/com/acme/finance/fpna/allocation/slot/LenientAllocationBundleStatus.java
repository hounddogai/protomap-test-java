package com.acme.finance.fpna.allocation.slot;

/** Where a lenient allocation bundle is in its life cycle. */
public enum LenientAllocationBundleStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    LenientAllocationBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
