package com.acme.finance.revrec.performanceobligation.milestone;

public final class PerformanceObligationSnapshots {
    private PerformanceObligationSnapshots() {}

    /** Starts a performance obligation snapshot in status draft. */
    public static PerformanceObligationSnapshot newPerformanceObligationSnapshot(String code, String title) {
        return new PerformanceObligationSnapshot(
                code,
                title,
                0.0,
                "",
                0,
                0,
                0,
                0,
                0.0,
                0,
                PerformanceObligationSnapshotStatus.DRAFT);
    }
}
