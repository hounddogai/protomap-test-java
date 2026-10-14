package com.acme.finance.investor.capitalcall.forecast;

/** Where a adaptive capital call forecast is in its life cycle. */
public enum AdaptiveCapitalCallForecastStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    AdaptiveCapitalCallForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
