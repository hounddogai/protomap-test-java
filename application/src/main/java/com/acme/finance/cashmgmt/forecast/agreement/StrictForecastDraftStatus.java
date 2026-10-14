package com.acme.finance.cashmgmt.forecast.agreement;

/** Where a strict forecast draft is in its life cycle. */
public enum StrictForecastDraftStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    StrictForecastDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
