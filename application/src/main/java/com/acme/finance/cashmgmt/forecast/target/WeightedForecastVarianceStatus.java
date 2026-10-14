package com.acme.finance.cashmgmt.forecast.target;

/** Where a weighted forecast variance is in its life cycle. */
public enum WeightedForecastVarianceStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    WeightedForecastVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
