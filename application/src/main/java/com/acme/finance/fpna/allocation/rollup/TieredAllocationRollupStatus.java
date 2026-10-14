package com.acme.finance.fpna.allocation.rollup;

/** Where a tiered allocation rollup is in its life cycle. */
public enum TieredAllocationRollupStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    TieredAllocationRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
