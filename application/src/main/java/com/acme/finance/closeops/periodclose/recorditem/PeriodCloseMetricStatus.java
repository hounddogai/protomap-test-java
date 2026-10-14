package com.acme.finance.closeops.periodclose.recorditem;

/** Where a period close metric is in its life cycle. */
public enum PeriodCloseMetricStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PeriodCloseMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
