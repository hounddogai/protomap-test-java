package com.acme.finance.investor.allocation.entry;

/** Where a weighted allocation entry is in its life cycle. */
public enum WeightedAllocationEntryStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    WeightedAllocationEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
