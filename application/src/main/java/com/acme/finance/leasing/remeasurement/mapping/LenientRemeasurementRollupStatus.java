package com.acme.finance.leasing.remeasurement.mapping;

/** Where a lenient remeasurement rollup is in its life cycle. */
public enum LenientRemeasurementRollupStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    LenientRemeasurementRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
