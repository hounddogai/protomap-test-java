package com.acme.finance.leasing.remeasurement.slot;

/** Where a remeasurement review is in its life cycle. */
public enum RemeasurementReviewStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    RemeasurementReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
