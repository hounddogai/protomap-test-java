package com.acme.finance.closeops.journal.tier;

public final class JournalTiers {
    private JournalTiers() {}

    /** Starts a journal tier in status requested. */
    public static JournalTier newJournalTier(String code, String title) {
        return new JournalTier(code, title, "", false, 0, 0.0, 0.0, "", 0, JournalTierStatus.REQUESTED);
    }
}
