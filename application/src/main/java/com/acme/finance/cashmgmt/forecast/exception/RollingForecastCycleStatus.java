package com.acme.finance.cashmgmt.forecast.exception;

/** Where a rolling forecast cycle is in its life cycle. */
public enum RollingForecastCycleStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RollingForecastCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
