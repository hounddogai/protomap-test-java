package com.acme.finance.leasing.remeasurement.baseline;

/** Where a strict remeasurement budget is in its life cycle. */
public enum StrictRemeasurementBudgetStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    StrictRemeasurementBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
