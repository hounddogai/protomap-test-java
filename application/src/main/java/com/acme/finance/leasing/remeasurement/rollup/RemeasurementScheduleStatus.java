package com.acme.finance.leasing.remeasurement.rollup;

/** Where a remeasurement schedule is in its life cycle. */
public enum RemeasurementScheduleStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RemeasurementScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
