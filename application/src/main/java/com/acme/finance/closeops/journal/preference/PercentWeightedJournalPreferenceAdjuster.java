package com.acme.finance.closeops.journal.preference;

public record PercentWeightedJournalPreferenceAdjuster(double percent) implements WeightedJournalPreferenceModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WeightedJournalPreference item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
