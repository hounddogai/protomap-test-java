package com.acme.finance.leasing.remeasurement.plan;

/** Where a fallback remeasurement snapshot is in its life cycle. */
public enum FallbackRemeasurementSnapshotStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    FallbackRemeasurementSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
