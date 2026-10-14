package com.acme.finance.cashmgmt.sweep.batch;

/** Where a weighted sweep forecast is in its life cycle. */
public enum WeightedSweepForecastStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    WeightedSweepForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
