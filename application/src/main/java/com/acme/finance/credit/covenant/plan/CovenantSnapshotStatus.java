package com.acme.finance.credit.covenant.plan;

/** Where a covenant snapshot is in its life cycle. */
public enum CovenantSnapshotStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    CovenantSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
