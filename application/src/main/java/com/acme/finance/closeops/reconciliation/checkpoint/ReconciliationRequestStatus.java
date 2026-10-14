package com.acme.finance.closeops.reconciliation.checkpoint;

/** Where a reconciliation request is in its life cycle. */
public enum ReconciliationRequestStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ReconciliationRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
