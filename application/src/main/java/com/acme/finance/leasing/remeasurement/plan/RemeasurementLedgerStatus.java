package com.acme.finance.leasing.remeasurement.plan;

/** Where a remeasurement ledger is in its life cycle. */
public enum RemeasurementLedgerStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    RemeasurementLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
