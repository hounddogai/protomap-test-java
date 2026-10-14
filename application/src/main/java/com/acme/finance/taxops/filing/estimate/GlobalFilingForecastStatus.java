package com.acme.finance.taxops.filing.estimate;

/** Where a global filing forecast is in its life cycle. */
public enum GlobalFilingForecastStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    GlobalFilingForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
