package com.acme.finance.cashmgmt.forecast.forecastaudit;

/** Where a weighted forecast batch is in its life cycle. */
public enum WeightedForecastBatchStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    WeightedForecastBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
