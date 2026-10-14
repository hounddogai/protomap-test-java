package com.acme.finance.leasing.remeasurement.rule;

/** Where a scheduled remeasurement override is in its life cycle. */
public enum ScheduledRemeasurementOverrideStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ScheduledRemeasurementOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
