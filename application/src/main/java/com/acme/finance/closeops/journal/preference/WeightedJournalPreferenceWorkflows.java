package com.acme.finance.closeops.journal.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WeightedJournalPreferenceWorkflows {
    private WeightedJournalPreferenceWorkflows() {}

    public static WeightedJournalPreferenceService newWeightedJournalPreferenceService(WeightedJournalPreferenceStore store, Clock clock) {
        return new WeightedJournalPreferenceService(
                store,
                WeightedJournalPreferenceRules.defaultWeightedJournalPreferenceValidator(),
                clock,
                new ArrayList<>(),
                WeightedJournalPreferenceEngines.defaultWeightedJournalPreferenceEngine());
    }
}
