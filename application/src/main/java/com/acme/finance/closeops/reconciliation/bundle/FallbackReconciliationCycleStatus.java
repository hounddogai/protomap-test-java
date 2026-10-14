package com.acme.finance.closeops.reconciliation.bundle;

/** Where a fallback reconciliation cycle is in its life cycle. */
public enum FallbackReconciliationCycleStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    FallbackReconciliationCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
