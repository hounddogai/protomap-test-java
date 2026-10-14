package com.acme.finance.closeops.reconciliation.milestone;

/** Where a reconciliation entry is in its life cycle. */
public enum ReconciliationEntryStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    ReconciliationEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
