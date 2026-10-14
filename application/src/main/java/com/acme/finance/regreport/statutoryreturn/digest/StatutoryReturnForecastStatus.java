package com.acme.finance.regreport.statutoryreturn.digest;

/** Where a statutory return forecast is in its life cycle. */
public enum StatutoryReturnForecastStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    StatutoryReturnForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
