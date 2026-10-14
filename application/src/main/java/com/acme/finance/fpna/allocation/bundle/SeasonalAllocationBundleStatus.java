package com.acme.finance.fpna.allocation.bundle;

/** Where a seasonal allocation bundle is in its life cycle. */
public enum SeasonalAllocationBundleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    SeasonalAllocationBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
