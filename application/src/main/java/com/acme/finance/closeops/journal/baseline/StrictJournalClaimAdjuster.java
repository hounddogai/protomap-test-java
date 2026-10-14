package com.acme.finance.closeops.journal.baseline;

/** One step of the strict journal claim calculation. */
public interface StrictJournalClaimAdjuster {
    String describe();

    double adjust(StrictJournalClaim item, double value);
}
