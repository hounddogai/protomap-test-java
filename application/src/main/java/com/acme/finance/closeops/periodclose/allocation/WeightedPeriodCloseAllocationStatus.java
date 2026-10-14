package com.acme.finance.closeops.periodclose.allocation;

/** Where a weighted period close allocation is in its life cycle. */
public enum WeightedPeriodCloseAllocationStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    WeightedPeriodCloseAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
