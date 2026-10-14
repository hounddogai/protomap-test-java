package com.acme.finance.cashmgmt.forecast.summary;

/** Where a forecast summary is in its life cycle. */
public enum ForecastSummaryStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    ForecastSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
