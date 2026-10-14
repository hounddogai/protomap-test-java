package com.acme.finance.cashmgmt.sweep.sweepnotice;

/** Where a primary sweep forecast is in its life cycle. */
public enum PrimarySweepForecastStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PrimarySweepForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
