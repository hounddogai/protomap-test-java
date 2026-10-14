package com.acme.finance.closeops.periodclose.recorditem;

public final class RollingPeriodCloseSnapshots {
    private RollingPeriodCloseSnapshots() {}

    /** Starts a rolling period close snapshot in status new. */
    public static RollingPeriodCloseSnapshot newRollingPeriodCloseSnapshot(String code, String title) {
        return new RollingPeriodCloseSnapshot(code, title, 0, "", false, 0.0, RollingPeriodCloseSnapshotStatus.NEW);
    }
}
