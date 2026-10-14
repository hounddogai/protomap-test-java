package com.acme.finance.cashmgmt.sweep.slot;

/** Where a rolling sweep forecast is in its life cycle. */
public enum RollingSweepForecastStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RollingSweepForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
