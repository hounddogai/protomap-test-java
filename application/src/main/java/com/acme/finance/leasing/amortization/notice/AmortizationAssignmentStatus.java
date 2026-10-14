package com.acme.finance.leasing.amortization.notice;

/** Where a amortization assignment is in its life cycle. */
public enum AmortizationAssignmentStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    AmortizationAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
