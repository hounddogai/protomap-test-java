package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

/** Where a batched reconciliation cycle is in its life cycle. */
public enum BatchedReconciliationCycleStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    BatchedReconciliationCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
