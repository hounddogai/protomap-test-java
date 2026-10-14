package com.acme.finance.closeops.reconciliation.estimate;

/** Where a reconciliation window is in its life cycle. */
public enum ReconciliationWindowStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ReconciliationWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
