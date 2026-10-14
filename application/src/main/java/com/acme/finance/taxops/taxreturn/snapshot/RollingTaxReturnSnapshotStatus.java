package com.acme.finance.taxops.taxreturn.snapshot;

/** Where a rolling tax return snapshot is in its life cycle. */
public enum RollingTaxReturnSnapshotStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    RollingTaxReturnSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
