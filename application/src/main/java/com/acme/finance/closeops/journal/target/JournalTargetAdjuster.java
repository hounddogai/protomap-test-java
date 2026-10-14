package com.acme.finance.closeops.journal.target;

/** One step of the journal target calculation. */
public interface JournalTargetAdjuster {
    String describe();

    double adjust(JournalTarget item, double value);
}
