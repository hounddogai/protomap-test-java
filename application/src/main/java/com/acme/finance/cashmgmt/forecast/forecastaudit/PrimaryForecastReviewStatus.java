package com.acme.finance.cashmgmt.forecast.forecastaudit;

/** Where a primary forecast review is in its life cycle. */
public enum PrimaryForecastReviewStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PrimaryForecastReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
