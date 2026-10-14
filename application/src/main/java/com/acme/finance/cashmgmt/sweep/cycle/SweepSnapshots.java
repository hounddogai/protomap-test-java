package com.acme.finance.cashmgmt.sweep.cycle;

public final class SweepSnapshots {
    private SweepSnapshots() {}

    /** Starts a sweep snapshot in status draft. */
    public static SweepSnapshot newSweepSnapshot(String code, String name) {
        return new SweepSnapshot(code, name, 0.0, "", 0, "", 0.0, SweepSnapshotStatus.DRAFT);
    }
}
