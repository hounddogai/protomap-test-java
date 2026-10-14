package com.acme.finance.cashmgmt.forecast.draft;

/** Where a forecast rollup is in its life cycle. */
public enum ForecastRollupStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ForecastRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
