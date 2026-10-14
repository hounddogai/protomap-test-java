package com.acme.finance.closeops.journal.mapping;

public final class JournalSummaries {
    private JournalSummaries() {}

    /** Starts a journal summary in status open. */
    public static JournalSummary newJournalSummary(String code, String title) {
        return new JournalSummary(code, title, 0, 0.0, "", 0.0, 0, 0, JournalSummaryStatus.OPEN);
    }
}
