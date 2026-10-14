package com.acme.finance.closeops.journal.journalforecast;

/** One step of the journal estimate calculation. */
public interface JournalEstimateAdjuster {
    String describe();

    double adjust(JournalEstimate item, double value);
}
