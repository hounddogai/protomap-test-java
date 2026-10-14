package com.acme.finance.taxops.filing.entry;

public final class FilingEntries {
    private FilingEntries() {}

    /** Starts a filing entry in status planned. */
    public static FilingEntry newFilingEntry(String code, String title) {
        return new FilingEntry(code, title, "", false, "", 0, FilingEntryStatus.PLANNED);
    }
}
