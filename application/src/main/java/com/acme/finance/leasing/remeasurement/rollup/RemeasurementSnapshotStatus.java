package com.acme.finance.leasing.remeasurement.rollup;

/** Where a remeasurement snapshot is in its life cycle. */
public enum RemeasurementSnapshotStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RemeasurementSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
