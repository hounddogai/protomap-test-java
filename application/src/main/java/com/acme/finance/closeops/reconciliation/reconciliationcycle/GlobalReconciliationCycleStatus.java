package com.acme.finance.closeops.reconciliation.reconciliationcycle;

/** Where a global reconciliation cycle is in its life cycle. */
public enum GlobalReconciliationCycleStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    GlobalReconciliationCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
