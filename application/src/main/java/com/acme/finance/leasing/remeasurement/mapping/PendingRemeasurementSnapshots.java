package com.acme.finance.leasing.remeasurement.mapping;

public final class PendingRemeasurementSnapshots {
    private PendingRemeasurementSnapshots() {}

    /** Starts a pending remeasurement snapshot in status draft. */
    public static PendingRemeasurementSnapshot newPendingRemeasurementSnapshot(String code, String label) {
        return new PendingRemeasurementSnapshot(
                code,
                label,
                0.0,
                "",
                "",
                0.0,
                "",
                0.0,
                PendingRemeasurementSnapshotStatus.DRAFT);
    }
}
