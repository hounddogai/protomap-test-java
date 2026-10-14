package com.acme.finance.leasing.rightofuse.allocation;

/** Where a weighted right of use allocation is in its life cycle. */
public enum WeightedRightOfUseAllocationStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    WeightedRightOfUseAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
