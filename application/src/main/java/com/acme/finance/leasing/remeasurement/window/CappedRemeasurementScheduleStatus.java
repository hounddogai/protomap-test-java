package com.acme.finance.leasing.remeasurement.window;

/** Where a capped remeasurement schedule is in its life cycle. */
public enum CappedRemeasurementScheduleStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    CappedRemeasurementScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
