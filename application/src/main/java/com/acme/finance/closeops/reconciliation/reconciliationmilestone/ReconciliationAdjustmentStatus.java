package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

/** Where a reconciliation adjustment is in its life cycle. */
public enum ReconciliationAdjustmentStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ReconciliationAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
