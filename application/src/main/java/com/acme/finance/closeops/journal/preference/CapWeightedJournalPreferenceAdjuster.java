package com.acme.finance.closeops.journal.preference;

public record CapWeightedJournalPreferenceAdjuster(double cap) implements WeightedJournalPreferenceModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedJournalPreference item, double value) {
        return Math.min(value, cap);
    }
}
