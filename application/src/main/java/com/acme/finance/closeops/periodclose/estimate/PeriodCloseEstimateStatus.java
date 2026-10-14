package com.acme.finance.closeops.periodclose.estimate;

/** Where a period close estimate is in its life cycle. */
public enum PeriodCloseEstimateStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PeriodCloseEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
