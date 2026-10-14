package com.acme.finance.cashmgmt.forecast.slot;

/** Where a forecast rule is in its life cycle. */
public enum ForecastRuleStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ForecastRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
