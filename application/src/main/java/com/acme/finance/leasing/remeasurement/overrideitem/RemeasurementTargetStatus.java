package com.acme.finance.leasing.remeasurement.overrideitem;

/** Where a remeasurement target is in its life cycle. */
public enum RemeasurementTargetStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    RemeasurementTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
