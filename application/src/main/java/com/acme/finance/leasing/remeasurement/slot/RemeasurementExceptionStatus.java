package com.acme.finance.leasing.remeasurement.slot;

/** Where a remeasurement exception is in its life cycle. */
public enum RemeasurementExceptionStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    RemeasurementExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
