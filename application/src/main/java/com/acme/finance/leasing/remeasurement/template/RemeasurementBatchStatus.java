package com.acme.finance.leasing.remeasurement.template;

/** Where a remeasurement batch is in its life cycle. */
public enum RemeasurementBatchStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    RemeasurementBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
