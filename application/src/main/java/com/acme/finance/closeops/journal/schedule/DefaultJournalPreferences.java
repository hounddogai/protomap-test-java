package com.acme.finance.closeops.journal.schedule;

import java.util.HashMap;

public final class DefaultJournalPreferences {
    private DefaultJournalPreferences() {}

    /** Starts a default journal preference in status proposed. */
    public static DefaultJournalPreference newDefaultJournalPreference(String code, String title) {
        return new DefaultJournalPreference(
                code,
                title,
                0.0,
                0.0,
                "",
                "",
                0,
                new HashMap<>(),
                DefaultJournalPreferenceStatus.PROPOSED);
    }
}
