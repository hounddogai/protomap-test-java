package com.acme.finance.leasing.renewal.forecast;

/** Where a manual renewal forecast is in its life cycle. */
public enum ManualRenewalForecastStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ManualRenewalForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
