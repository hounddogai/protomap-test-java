package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

/** Where a batched reconciliation request is in its life cycle. */
public enum BatchedReconciliationRequestStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    BatchedReconciliationRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
