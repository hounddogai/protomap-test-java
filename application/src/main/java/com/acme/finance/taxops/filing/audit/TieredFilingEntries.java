package com.acme.finance.taxops.filing.audit;

public final class TieredFilingEntries {
    private TieredFilingEntries() {}

    /** Starts a tiered filing entry in status new. */
    public static TieredFilingEntry newTieredFilingEntry(String code, String title) {
        return new TieredFilingEntry(code, title, 0, false, "", 0, TieredFilingEntryStatus.NEW);
    }
}
