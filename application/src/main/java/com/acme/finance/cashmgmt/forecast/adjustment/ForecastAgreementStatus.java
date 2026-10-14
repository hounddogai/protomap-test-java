package com.acme.finance.cashmgmt.forecast.adjustment;

/** Where a forecast agreement is in its life cycle. */
public enum ForecastAgreementStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    ForecastAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
