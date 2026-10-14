package com.acme.finance.closeops.journal.baseline;

public final class JournalBaselines {
    private JournalBaselines() {}

    /** Starts a journal baseline in status new. */
    public static JournalBaseline newJournalBaseline(String code, String name) {
        return new JournalBaseline(code, name, "", 0, "", 0.0, "", "", "", 0.0, JournalBaselineStatus.NEW);
    }
}
