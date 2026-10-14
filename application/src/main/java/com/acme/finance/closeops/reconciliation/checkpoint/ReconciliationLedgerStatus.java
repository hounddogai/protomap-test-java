package com.acme.finance.closeops.reconciliation.checkpoint;

/** Where a reconciliation ledger is in its life cycle. */
public enum ReconciliationLedgerStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    ReconciliationLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
