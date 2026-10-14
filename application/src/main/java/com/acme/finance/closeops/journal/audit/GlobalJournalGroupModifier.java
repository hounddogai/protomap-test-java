package com.acme.finance.closeops.journal.audit;

/** One step of the global journal group calculation. */
public interface GlobalJournalGroupModifier {
    String describe();

    double adjust(GlobalJournalGroup item, double value);
}
