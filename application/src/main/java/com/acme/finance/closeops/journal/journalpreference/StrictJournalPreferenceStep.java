package com.acme.finance.closeops.journal.journalpreference;

/** One step of the strict journal preference calculation. */
public interface StrictJournalPreferenceStep {
    String describe();

    double adjust(StrictJournalPreference item, double value);
}
