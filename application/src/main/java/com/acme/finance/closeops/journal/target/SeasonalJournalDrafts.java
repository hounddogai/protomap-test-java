package com.acme.finance.closeops.journal.target;

public final class SeasonalJournalDrafts {
    private SeasonalJournalDrafts() {}

    /** Starts a seasonal journal draft in status idle. */
    public static SeasonalJournalDraft newSeasonalJournalDraft(String code, String title) {
        return new SeasonalJournalDraft(code, title, 0, 0, "", 0, 0, 0, SeasonalJournalDraftStatus.IDLE);
    }
}
