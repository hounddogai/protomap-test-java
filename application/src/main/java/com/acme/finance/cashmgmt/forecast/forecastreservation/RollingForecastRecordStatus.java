package com.acme.finance.cashmgmt.forecast.forecastreservation;

/** Where a rolling forecast record is in its life cycle. */
public enum RollingForecastRecordStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RollingForecastRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
