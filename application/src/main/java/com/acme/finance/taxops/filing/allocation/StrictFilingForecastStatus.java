package com.acme.finance.taxops.filing.allocation;

/** Where a strict filing forecast is in its life cycle. */
public enum StrictFilingForecastStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    StrictFilingForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
