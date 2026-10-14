package com.acme.finance.cashmgmt.pool.threshold;

public final class PoolRecords {
    private PoolRecords() {}

    /** Starts a pool record in status idle. */
    public static PoolRecord newPoolRecord(String code, String name) {
        return new PoolRecord(code, name, 0.0, 0.0, "", "", 0.0, false, PoolRecordStatus.IDLE);
    }
}
