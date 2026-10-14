package com.acme.finance.leasing.remeasurement.metric;

/** Where a remeasurement request is in its life cycle. */
public enum RemeasurementRequestStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RemeasurementRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
