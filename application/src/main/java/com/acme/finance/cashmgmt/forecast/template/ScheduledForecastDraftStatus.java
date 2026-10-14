package com.acme.finance.cashmgmt.forecast.template;

/** Where a scheduled forecast draft is in its life cycle. */
public enum ScheduledForecastDraftStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ScheduledForecastDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
