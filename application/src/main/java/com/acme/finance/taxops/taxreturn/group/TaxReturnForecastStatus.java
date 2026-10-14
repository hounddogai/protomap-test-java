package com.acme.finance.taxops.taxreturn.group;

/** Where a tax return forecast is in its life cycle. */
public enum TaxReturnForecastStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    TaxReturnForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
