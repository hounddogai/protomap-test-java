package com.acme.finance.investor.allocation.allocationvariance;

/** Where a fallback allocation forecast is in its life cycle. */
public enum FallbackAllocationForecastStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    FallbackAllocationForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
