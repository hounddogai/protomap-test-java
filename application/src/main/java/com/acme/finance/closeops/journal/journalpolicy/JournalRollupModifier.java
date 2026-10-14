package com.acme.finance.closeops.journal.journalpolicy;

/** One step of the journal rollup calculation. */
public interface JournalRollupModifier {
    String describe();

    double adjust(JournalRollup item, double value);
}
