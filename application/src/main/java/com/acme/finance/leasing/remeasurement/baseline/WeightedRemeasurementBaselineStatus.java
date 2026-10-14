package com.acme.finance.leasing.remeasurement.baseline;

/** Where a weighted remeasurement baseline is in its life cycle. */
public enum WeightedRemeasurementBaselineStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    WeightedRemeasurementBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
