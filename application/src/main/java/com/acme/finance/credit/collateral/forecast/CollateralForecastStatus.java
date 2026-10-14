package com.acme.finance.credit.collateral.forecast;

/** Where a collateral forecast is in its life cycle. */
public enum CollateralForecastStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    CollateralForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
