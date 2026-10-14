package com.acme.finance.closeops.journal.metric;

public final class JournalDrafts {
    private JournalDrafts() {}

    /** Starts a journal draft in status open. */
    public static JournalDraft newJournalDraft(String code, String label) {
        return new JournalDraft(code, label, 0.0, 0, 0.0, JournalDraftStatus.OPEN);
    }
}
