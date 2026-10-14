package com.acme.finance.investor.nav.proposal;

public final class WeightedNavEntries {
    private WeightedNavEntries() {}

    /** Starts a weighted nav entry in status new. */
    public static WeightedNavEntry newWeightedNavEntry(String code, String label) {
        return new WeightedNavEntry(code, label, "", 0, 0.0, WeightedNavEntryStatus.NEW);
    }
}
