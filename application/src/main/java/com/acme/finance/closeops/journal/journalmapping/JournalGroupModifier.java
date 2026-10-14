package com.acme.finance.closeops.journal.journalmapping;

/** One step of the journal group calculation. */
public interface JournalGroupModifier {
    String describe();

    double adjust(JournalGroup item, double value);
}
