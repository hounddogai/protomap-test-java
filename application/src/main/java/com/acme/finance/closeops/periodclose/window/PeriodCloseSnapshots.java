package com.acme.finance.closeops.periodclose.window;

public final class PeriodCloseSnapshots {
    private PeriodCloseSnapshots() {}

    /** Starts a period close snapshot in status idle. */
    public static PeriodCloseSnapshot newPeriodCloseSnapshot(String code, String title) {
        return new PeriodCloseSnapshot(code, title, 0, 0, "", 0.0, "", 0.0, "", "", PeriodCloseSnapshotStatus.IDLE);
    }
}
