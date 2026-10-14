package com.acme.finance.closeops.journal.score;

/** One step of the journal score calculation. */
public interface JournalScoreAdjuster {
    String describe();

    double adjust(JournalScore item, double value);
}
