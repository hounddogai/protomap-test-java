package com.acme.finance.closeops.journal.score;

/** One step of the journal threshold calculation. */
public interface JournalThresholdAdjuster {
    String describe();

    double adjust(JournalThreshold item, double value);
}
