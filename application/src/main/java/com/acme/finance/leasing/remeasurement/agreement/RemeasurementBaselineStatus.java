package com.acme.finance.leasing.remeasurement.agreement;

/** Where a remeasurement baseline is in its life cycle. */
public enum RemeasurementBaselineStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RemeasurementBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
