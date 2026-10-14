package com.acme.finance.cashmgmt.forecast.estimate;

/** Where a weighted forecast cycle is in its life cycle. */
public enum WeightedForecastCycleStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    WeightedForecastCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
