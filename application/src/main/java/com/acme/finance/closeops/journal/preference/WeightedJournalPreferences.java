package com.acme.finance.closeops.journal.preference;

public final class WeightedJournalPreferences {
    private WeightedJournalPreferences() {}

    /** Starts a weighted journal preference in status new. */
    public static WeightedJournalPreference newWeightedJournalPreference(String code, String name) {
        return new WeightedJournalPreference(code, name, 0, false, 0, 0, WeightedJournalPreferenceStatus.NEW);
    }
}
