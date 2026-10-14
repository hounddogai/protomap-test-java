package com.acme.finance.leasing.remeasurement.overrideitem;

/** Where a remeasurement override is in its life cycle. */
public enum RemeasurementOverrideStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    RemeasurementOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
