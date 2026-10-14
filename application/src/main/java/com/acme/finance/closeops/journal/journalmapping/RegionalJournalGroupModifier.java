package com.acme.finance.closeops.journal.journalmapping;

/** One step of the regional journal group calculation. */
public interface RegionalJournalGroupModifier {
    String describe();

    double adjust(RegionalJournalGroup item, double value);
}
