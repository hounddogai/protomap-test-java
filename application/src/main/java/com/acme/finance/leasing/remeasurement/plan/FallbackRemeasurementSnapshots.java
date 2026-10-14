package com.acme.finance.leasing.remeasurement.plan;

public final class FallbackRemeasurementSnapshots {
    private FallbackRemeasurementSnapshots() {}

    /** Starts a fallback remeasurement snapshot in status idle. */
    public static FallbackRemeasurementSnapshot newFallbackRemeasurementSnapshot(String code, String title) {
        return new FallbackRemeasurementSnapshot(
                code,
                title,
                0.0,
                0,
                0.0,
                "",
                0.0,
                "",
                FallbackRemeasurementSnapshotStatus.IDLE);
    }
}
