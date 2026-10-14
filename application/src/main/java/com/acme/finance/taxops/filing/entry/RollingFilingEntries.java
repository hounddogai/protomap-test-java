package com.acme.finance.taxops.filing.entry;

public final class RollingFilingEntries {
    private RollingFilingEntries() {}

    /** Starts a rolling filing entry in status new. */
    public static RollingFilingEntry newRollingFilingEntry(String code, String label) {
        return new RollingFilingEntry(code, label, 0, 0.0, 0.0, "", false, RollingFilingEntryStatus.NEW);
    }
}
