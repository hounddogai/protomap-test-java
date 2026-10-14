package com.acme.finance.closeops.journal.tier;

/** One step of the journal tier calculation. */
public interface JournalTierModifier {
    String describe();

    double adjust(JournalTier item, double value);
}
