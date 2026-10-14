package com.acme.finance.revrec.performanceobligation.obligationledger;

/** Where a performance obligation reservation is in its life cycle. */
public enum PerformanceObligationReservationStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PerformanceObligationReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
