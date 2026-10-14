package com.acme.finance.closeops.journal.batch;

/** One step of the journal batch calculation. */
public interface JournalBatchAdjuster {
    String describe();

    double adjust(JournalBatch item, double value);
}
