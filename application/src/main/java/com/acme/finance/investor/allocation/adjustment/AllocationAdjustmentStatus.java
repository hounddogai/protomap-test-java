package com.acme.finance.investor.allocation.adjustment;

/** Where a allocation adjustment is in its life cycle. */
public enum AllocationAdjustmentStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    AllocationAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
