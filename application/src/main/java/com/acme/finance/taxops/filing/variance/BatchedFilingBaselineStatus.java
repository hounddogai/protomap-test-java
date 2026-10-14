package com.acme.finance.taxops.filing.variance;

/** Where a batched filing baseline is in its life cycle. */
public enum BatchedFilingBaselineStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    BatchedFilingBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
