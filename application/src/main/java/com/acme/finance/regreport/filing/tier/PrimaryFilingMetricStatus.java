package com.acme.finance.regreport.filing.tier;

/** Where a primary filing metric is in its life cycle. */
public enum PrimaryFilingMetricStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PrimaryFilingMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
