package com.acme.finance.closeops.journal.preference;

import java.util.ArrayList;
import java.util.List;

public final class WeightedJournalPreferenceEngines {
    private WeightedJournalPreferenceEngines() {}

    public static WeightedJournalPreferenceEngine defaultWeightedJournalPreferenceEngine() {
        return new WeightedJournalPreferenceEngine(
                new ArrayList<>(List.of(
                        new MinimumWeightedJournalPreferenceAdjuster(19.8),
                        new CapWeightedJournalPreferenceAdjuster(27904.0),
                        new TieredWeightedJournalPreferenceAdjuster(
                                new ArrayList<>(List.of(983.0, 8358.0)),
                                new ArrayList<>(List.of(0.93, 1.18))),
                        new PercentWeightedJournalPreferenceAdjuster(-14.7))),
                new ArrayList<>(),
                3.0,
                87617.2);
    }
}
