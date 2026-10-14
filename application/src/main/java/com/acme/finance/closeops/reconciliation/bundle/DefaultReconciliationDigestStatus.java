package com.acme.finance.closeops.reconciliation.bundle;

/** Where a default reconciliation digest is in its life cycle. */
public enum DefaultReconciliationDigestStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    DefaultReconciliationDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
