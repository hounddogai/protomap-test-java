package com.acme.finance.cashmgmt.forecast.draft;

/** Where a forecast draft is in its life cycle. */
public enum ForecastDraftStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ForecastDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
