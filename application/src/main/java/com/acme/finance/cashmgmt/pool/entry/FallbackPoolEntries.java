package com.acme.finance.cashmgmt.pool.entry;

public final class FallbackPoolEntries {
    private FallbackPoolEntries() {}

    /** Starts a fallback pool entry in status open. */
    public static FallbackPoolEntry newFallbackPoolEntry(String code, String label) {
        return new FallbackPoolEntry(code, label, 0.0, 0.0, "", 0.0, 0.0, FallbackPoolEntryStatus.OPEN);
    }
}
