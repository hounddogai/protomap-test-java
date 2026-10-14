package com.acme.finance.cashmgmt.pool.allocation;

public final class PoolEntries {
    private PoolEntries() {}

    /** Starts a pool entry in status requested. */
    public static PoolEntry newPoolEntry(String code, String label) {
        return new PoolEntry(code, label, 0.0, "", "", false, 0, PoolEntryStatus.REQUESTED);
    }
}
