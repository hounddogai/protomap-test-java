package com.acme.finance.closeops.reconciliation.reconciliationcycle;

/** Where a reconciliation profile is in its life cycle. */
public enum ReconciliationProfileStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ReconciliationProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
