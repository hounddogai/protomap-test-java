package com.acme.finance.revrec.schedule.globalschedulebatch;

/** Where a adaptive schedule forecast is in its life cycle. */
public enum AdaptiveScheduleForecastStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    AdaptiveScheduleForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
