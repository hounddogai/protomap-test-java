package com.acme.finance.cashmgmt.forecast.budget;

/** Where a batched forecast exception is in its life cycle. */
public enum BatchedForecastExceptionStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    BatchedForecastExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
