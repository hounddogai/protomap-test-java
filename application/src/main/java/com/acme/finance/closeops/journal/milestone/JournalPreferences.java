package com.acme.finance.closeops.journal.milestone;

public final class JournalPreferences {
    private JournalPreferences() {}

    /** Starts a journal preference in status draft. */
    public static JournalPreference newJournalPreference(String code, String label) {
        return new JournalPreference(code, label, "", 0, "", "", JournalPreferenceStatus.DRAFT);
    }
}
