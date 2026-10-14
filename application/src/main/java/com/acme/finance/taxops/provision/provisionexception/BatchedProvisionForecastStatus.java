package com.acme.finance.taxops.provision.provisionexception;

/** Where a batched provision forecast is in its life cycle. */
public enum BatchedProvisionForecastStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    BatchedProvisionForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
