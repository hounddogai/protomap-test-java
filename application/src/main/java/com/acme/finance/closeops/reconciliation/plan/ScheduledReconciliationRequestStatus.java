package com.acme.finance.closeops.reconciliation.plan;

/** Where a scheduled reconciliation request is in its life cycle. */
public enum ScheduledReconciliationRequestStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    ScheduledReconciliationRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
