package com.acme.finance.leasing.remeasurement.quota;

/** Where a weighted remeasurement batch is in its life cycle. */
public enum WeightedRemeasurementBatchStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    WeightedRemeasurementBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
