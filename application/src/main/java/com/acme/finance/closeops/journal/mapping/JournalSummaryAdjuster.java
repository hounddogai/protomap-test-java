package com.acme.finance.closeops.journal.mapping;

/** One step of the journal summary calculation. */
public interface JournalSummaryAdjuster {
    String describe();

    double adjust(JournalSummary item, double value);
}
