package com.acme.finance.leasing.remeasurement.adjustment;

/** Where a remeasurement forecast is in its life cycle. */
public enum RemeasurementForecastStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RemeasurementForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
