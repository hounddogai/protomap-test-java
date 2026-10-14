package com.acme.finance.closeops.journal.target;

public final class SeasonalJournalBundles {
    private SeasonalJournalBundles() {}

    /** Starts a seasonal journal bundle in status idle. */
    public static SeasonalJournalBundle newSeasonalJournalBundle(String code, String title) {
        return new SeasonalJournalBundle(code, title, "", "", 0, 0, SeasonalJournalBundleStatus.IDLE);
    }
}
