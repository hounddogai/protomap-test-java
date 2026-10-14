package com.acme.finance.closeops.reconciliation.metric;

/** Where a reconciliation exception is in its life cycle. */
public enum ReconciliationExceptionStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    ReconciliationExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
