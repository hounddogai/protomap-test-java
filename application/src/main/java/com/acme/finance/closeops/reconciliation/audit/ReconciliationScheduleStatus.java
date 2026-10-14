package com.acme.finance.closeops.reconciliation.audit;

/** Where a reconciliation schedule is in its life cycle. */
public enum ReconciliationScheduleStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    ReconciliationScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
