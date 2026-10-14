package com.acme.finance.closeops.journal.preference;

import java.util.ArrayList;
import java.util.List;

public final class WeightedJournalPreferenceRules {
    private WeightedJournalPreferenceRules() {}

    public static WeightedJournalPreferenceValidator defaultWeightedJournalPreferenceValidator() {
        return new WeightedJournalPreferenceValidator(
                new ArrayList<>(List.of(
                        new WeightedJournalPreferenceActiveGuardRule(64),
                        new WeightedJournalPreferenceNameLengthRule(255),
                        new WeightedJournalPreferenceSequenceRangeRule(16, 120),
                        new WeightedJournalPreferenceRequiredCodeRule("weighted journal preference needs an entry"),
                        new WeightedJournalPreferenceTenorDaysRangeRule(80, 120))));
    }
}
