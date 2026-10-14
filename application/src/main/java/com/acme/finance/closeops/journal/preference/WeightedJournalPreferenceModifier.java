package com.acme.finance.closeops.journal.preference;

/** One step of the weighted journal preference calculation. */
public interface WeightedJournalPreferenceModifier {
    String describe();

    double adjust(WeightedJournalPreference item, double value);
}
