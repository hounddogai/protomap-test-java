package com.acme.finance.cashmgmt.sweep.sweepcycle;

public final class GlobalSweepSnapshots {
    private GlobalSweepSnapshots() {}

    /** Starts a global sweep snapshot in status created. */
    public static GlobalSweepSnapshot newGlobalSweepSnapshot(String code, String title) {
        return new GlobalSweepSnapshot(code, title, "", 0, 0, "", "", 0, GlobalSweepSnapshotStatus.CREATED);
    }
}
