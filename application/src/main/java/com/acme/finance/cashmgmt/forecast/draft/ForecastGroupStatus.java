package com.acme.finance.cashmgmt.forecast.draft;

/** Where a forecast group is in its life cycle. */
public enum ForecastGroupStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ForecastGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
