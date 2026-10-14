package com.acme.finance.cashmgmt.forecast.estimate;

/** Where a forecast quota is in its life cycle. */
public enum ForecastQuotaStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    ForecastQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
