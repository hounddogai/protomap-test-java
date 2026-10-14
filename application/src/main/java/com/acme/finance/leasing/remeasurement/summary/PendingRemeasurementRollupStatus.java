package com.acme.finance.leasing.remeasurement.summary;

/** Where a pending remeasurement rollup is in its life cycle. */
public enum PendingRemeasurementRollupStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PendingRemeasurementRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
