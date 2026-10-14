package com.acme.finance.closeops.reconciliation.adjustment;

/** Where a fallback reconciliation adjustment is in its life cycle. */
public enum FallbackReconciliationAdjustmentStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    FallbackReconciliationAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
