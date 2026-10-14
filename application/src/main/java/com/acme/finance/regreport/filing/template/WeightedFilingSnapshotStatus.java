package com.acme.finance.regreport.filing.template;

/** Where a weighted filing snapshot is in its life cycle. */
public enum WeightedFilingSnapshotStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    WeightedFilingSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
