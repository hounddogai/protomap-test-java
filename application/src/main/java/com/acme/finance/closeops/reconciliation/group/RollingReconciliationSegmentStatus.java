package com.acme.finance.closeops.reconciliation.group;

/** Where a rolling reconciliation segment is in its life cycle. */
public enum RollingReconciliationSegmentStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    RollingReconciliationSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
