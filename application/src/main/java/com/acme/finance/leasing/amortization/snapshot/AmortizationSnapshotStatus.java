package com.acme.finance.leasing.amortization.snapshot;

/** Where a amortization snapshot is in its life cycle. */
public enum AmortizationSnapshotStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    AmortizationSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
