package com.acme.finance.closeops.journal.threshold;

/** One step of the lenient journal threshold calculation. */
public interface LenientJournalThresholdFactor {
    String describe();

    double adjust(LenientJournalThreshold item, double value);
}
