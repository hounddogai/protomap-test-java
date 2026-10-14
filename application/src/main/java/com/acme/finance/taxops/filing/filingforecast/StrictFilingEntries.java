package com.acme.finance.taxops.filing.filingforecast;

public final class StrictFilingEntries {
    private StrictFilingEntries() {}

    /** Starts a strict filing entry in status created. */
    public static StrictFilingEntry newStrictFilingEntry(String code, String title) {
        return new StrictFilingEntry(code, title, "", 0, 0.0, "", 0.0, "", StrictFilingEntryStatus.CREATED);
    }
}
