package com.acme.finance.taxops.provision.preference;

/** Where a provision forecast is in its life cycle. */
public enum ProvisionForecastStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ProvisionForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
