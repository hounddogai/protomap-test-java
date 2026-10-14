package com.acme.finance.cashmgmt.forecast.estimate;

/** Where a default forecast review is in its life cycle. */
public enum DefaultForecastReviewStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    DefaultForecastReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
