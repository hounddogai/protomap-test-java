package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

/** Where a reconciliation digest is in its life cycle. */
public enum ReconciliationDigestStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ReconciliationDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
