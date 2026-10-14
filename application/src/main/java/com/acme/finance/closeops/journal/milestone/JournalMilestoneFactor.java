package com.acme.finance.closeops.journal.milestone;

/** One step of the journal milestone calculation. */
public interface JournalMilestoneFactor {
    String describe();

    double adjust(JournalMilestone item, double value);
}
