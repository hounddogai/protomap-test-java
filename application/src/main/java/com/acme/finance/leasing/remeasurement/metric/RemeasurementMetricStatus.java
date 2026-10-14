package com.acme.finance.leasing.remeasurement.metric;

/** Where a remeasurement metric is in its life cycle. */
public enum RemeasurementMetricStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    RemeasurementMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
