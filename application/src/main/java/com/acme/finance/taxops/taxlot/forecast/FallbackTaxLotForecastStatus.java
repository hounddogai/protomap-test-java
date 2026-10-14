package com.acme.finance.taxops.taxlot.forecast;

/** Where a fallback tax lot forecast is in its life cycle. */
public enum FallbackTaxLotForecastStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    FallbackTaxLotForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
