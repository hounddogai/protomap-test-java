package com.acme.finance.closeops.journal.schedule;

public final class LegacyJournalDrafts {
    private LegacyJournalDrafts() {}

    /** Starts a legacy journal draft in status open. */
    public static LegacyJournalDraft newLegacyJournalDraft(String code, String name) {
        return new LegacyJournalDraft(code, name, "", 0.0, 0, LegacyJournalDraftStatus.OPEN);
    }
}
