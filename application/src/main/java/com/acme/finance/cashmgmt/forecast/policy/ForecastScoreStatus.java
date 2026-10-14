package com.acme.finance.cashmgmt.forecast.policy;

/** Where a forecast score is in its life cycle. */
public enum ForecastScoreStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ForecastScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
