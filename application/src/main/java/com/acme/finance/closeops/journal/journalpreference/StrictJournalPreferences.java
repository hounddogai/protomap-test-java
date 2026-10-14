package com.acme.finance.closeops.journal.journalpreference;

public final class StrictJournalPreferences {
    private StrictJournalPreferences() {}

    /** Starts a strict journal preference in status draft. */
    public static StrictJournalPreference newStrictJournalPreference(String code, String title) {
        return new StrictJournalPreference(code, title, "", 0, "", "", StrictJournalPreferenceStatus.DRAFT);
    }
}
