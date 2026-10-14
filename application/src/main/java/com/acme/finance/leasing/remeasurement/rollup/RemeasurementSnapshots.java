package com.acme.finance.leasing.remeasurement.rollup;

public final class RemeasurementSnapshots {
    private RemeasurementSnapshots() {}

    /** Starts a remeasurement snapshot in status draft. */
    public static RemeasurementSnapshot newRemeasurementSnapshot(String code, String name) {
        return new RemeasurementSnapshot(code, name, 0, 0.0, 0.0, 0, "", "", RemeasurementSnapshotStatus.DRAFT);
    }
}
