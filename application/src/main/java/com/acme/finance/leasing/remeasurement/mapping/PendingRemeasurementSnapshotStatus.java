package com.acme.finance.leasing.remeasurement.mapping;

/** Where a pending remeasurement snapshot is in its life cycle. */
public enum PendingRemeasurementSnapshotStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PendingRemeasurementSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
