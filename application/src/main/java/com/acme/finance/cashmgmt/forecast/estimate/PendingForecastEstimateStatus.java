package com.acme.finance.cashmgmt.forecast.estimate;

/** Where a pending forecast estimate is in its life cycle. */
public enum PendingForecastEstimateStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PendingForecastEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
