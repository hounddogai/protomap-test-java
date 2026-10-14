package com.acme.finance.closeops.journal.tier;

import java.util.ArrayList;

public final class LenientJournalTiers {
    private LenientJournalTiers() {}

    /** Starts a lenient journal tier in status proposed. */
    public static LenientJournalTier newLenientJournalTier(String code, String label) {
        return new LenientJournalTier(code, label, 0, new ArrayList<>(), 0.0, LenientJournalTierStatus.PROPOSED);
    }
}
