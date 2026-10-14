package com.acme.finance.credit.exposure.variance;

/** Where a exposure forecast is in its life cycle. */
public enum ExposureForecastStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ExposureForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
