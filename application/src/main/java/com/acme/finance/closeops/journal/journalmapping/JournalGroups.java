package com.acme.finance.closeops.journal.journalmapping;

public final class JournalGroups {
    private JournalGroups() {}

    /** Starts a journal group in status created. */
    public static JournalGroup newJournalGroup(String code, String title) {
        return new JournalGroup(code, title, 0, "", 0.0, "", 0, 0.0, 0.0, false, 0, JournalGroupStatus.CREATED);
    }
}
