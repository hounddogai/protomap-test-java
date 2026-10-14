package com.acme.finance.closeops.journal.preference;

public record MinimumWeightedJournalPreferenceAdjuster(double minimum) implements WeightedJournalPreferenceModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedJournalPreference item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
