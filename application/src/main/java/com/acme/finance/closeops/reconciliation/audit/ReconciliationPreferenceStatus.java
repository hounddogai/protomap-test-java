package com.acme.finance.closeops.reconciliation.audit;

/** Where a reconciliation preference is in its life cycle. */
public enum ReconciliationPreferenceStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ReconciliationPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
