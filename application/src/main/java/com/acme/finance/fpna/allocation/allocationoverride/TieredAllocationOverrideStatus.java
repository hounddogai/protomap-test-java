package com.acme.finance.fpna.allocation.allocationoverride;

/** Where a tiered allocation override is in its life cycle. */
public enum TieredAllocationOverrideStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    TieredAllocationOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
