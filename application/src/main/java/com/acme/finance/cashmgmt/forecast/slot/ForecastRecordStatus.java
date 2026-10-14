package com.acme.finance.cashmgmt.forecast.slot;

/** Where a forecast record is in its life cycle. */
public enum ForecastRecordStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ForecastRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
