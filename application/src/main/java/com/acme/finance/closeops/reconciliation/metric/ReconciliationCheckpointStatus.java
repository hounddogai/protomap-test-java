package com.acme.finance.closeops.reconciliation.metric;

/** Where a reconciliation checkpoint is in its life cycle. */
public enum ReconciliationCheckpointStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ReconciliationCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
