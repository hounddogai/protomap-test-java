package com.acme.finance.closeops.periodclose.variance;

/** Where a period close policy is in its life cycle. */
public enum PeriodClosePolicyStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PeriodClosePolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
