package com.acme.finance.closeops.journal.score;

/** One step of the journal allocation calculation. */
public interface JournalAllocationAdjuster {
    String describe();

    double adjust(JournalAllocation item, double value);
}
