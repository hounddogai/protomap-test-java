package com.acme.finance.closeops.journal.mapping;

import java.util.HashMap;

public final class TieredJournalSummaries {
    private TieredJournalSummaries() {}

    /** Starts a tiered journal summary in status created. */
    public static TieredJournalSummary newTieredJournalSummary(String code, String title) {
        return new TieredJournalSummary(
                code,
                title,
                "",
                0.0,
                "",
                "",
                0.0,
                new HashMap<>(),
                false,
                TieredJournalSummaryStatus.CREATED);
    }
}
