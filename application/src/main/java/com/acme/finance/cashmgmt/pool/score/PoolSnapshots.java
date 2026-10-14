package com.acme.finance.cashmgmt.pool.score;

public final class PoolSnapshots {
    private PoolSnapshots() {}

    /** Starts a pool snapshot in status proposed. */
    public static PoolSnapshot newPoolSnapshot(String code, String name) {
        return new PoolSnapshot(code, name, "", 0, "", false, 0.0, "", "", 0, "", PoolSnapshotStatus.PROPOSED);
    }
}
