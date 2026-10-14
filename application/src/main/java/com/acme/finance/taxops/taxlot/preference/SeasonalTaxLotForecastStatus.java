package com.acme.finance.taxops.taxlot.preference;

/** Where a seasonal tax lot forecast is in its life cycle. */
public enum SeasonalTaxLotForecastStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    SeasonalTaxLotForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
