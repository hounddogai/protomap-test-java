package com.acme.finance.cashmgmt.forecast.slot;

/** Where a pending forecast slot is in its life cycle. */
public enum PendingForecastSlotStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PendingForecastSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
