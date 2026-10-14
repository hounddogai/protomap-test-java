package com.acme.finance.closeops.journal.reservation;

public final class RegionalJournalDrafts {
    private RegionalJournalDrafts() {}

    /** Starts a regional journal draft in status draft. */
    public static RegionalJournalDraft newRegionalJournalDraft(String code, String title) {
        return new RegionalJournalDraft(code, title, "", 0.0, "", 0, false, 0.0, RegionalJournalDraftStatus.DRAFT);
    }
}
