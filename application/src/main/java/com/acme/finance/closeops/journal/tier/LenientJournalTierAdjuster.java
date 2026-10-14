package com.acme.finance.closeops.journal.tier;

/** One step of the lenient journal tier calculation. */
public interface LenientJournalTierAdjuster {
    String describe();

    double adjust(LenientJournalTier item, double value);
}
