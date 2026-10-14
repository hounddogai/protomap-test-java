package com.acme.finance.credit.exposure.forecast;

/** Where a capped exposure forecast is in its life cycle. */
public enum CappedExposureForecastStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    CappedExposureForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
