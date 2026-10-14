package com.acme.finance.cashmgmt.forecast.summary;

/** Where a forecast batch is in its life cycle. */
public enum ForecastBatchStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ForecastBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
