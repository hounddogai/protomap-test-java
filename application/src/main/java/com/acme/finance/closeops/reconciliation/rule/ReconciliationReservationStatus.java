package com.acme.finance.closeops.reconciliation.rule;

/** Where a reconciliation reservation is in its life cycle. */
public enum ReconciliationReservationStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    ReconciliationReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
