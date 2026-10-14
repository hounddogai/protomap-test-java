package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

/** Where a reconciliation segment is in its life cycle. */
public enum ReconciliationSegmentStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    ReconciliationSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
