package com.acme.finance.cashmgmt.pool.audit;

public final class LegacyPoolEntries {
    private LegacyPoolEntries() {}

    /** Starts a legacy pool entry in status new. */
    public static LegacyPoolEntry newLegacyPoolEntry(String code, String label) {
        return new LegacyPoolEntry(code, label, "", false, "", 0, LegacyPoolEntryStatus.NEW);
    }
}
