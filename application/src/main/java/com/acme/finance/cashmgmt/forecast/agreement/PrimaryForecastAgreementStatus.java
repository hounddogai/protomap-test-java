package com.acme.finance.cashmgmt.forecast.agreement;

/** Where a primary forecast agreement is in its life cycle. */
public enum PrimaryForecastAgreementStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PrimaryForecastAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
