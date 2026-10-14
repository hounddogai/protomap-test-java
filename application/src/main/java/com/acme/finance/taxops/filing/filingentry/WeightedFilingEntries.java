package com.acme.finance.taxops.filing.filingentry;

public final class WeightedFilingEntries {
    private WeightedFilingEntries() {}

    /** Starts a weighted filing entry in status proposed. */
    public static WeightedFilingEntry newWeightedFilingEntry(String code, String name) {
        return new WeightedFilingEntry(code, name, 0, 0.0, 0, "", 0, false, "", WeightedFilingEntryStatus.PROPOSED);
    }
}
