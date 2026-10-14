package com.acme.finance.closeops.journal.schedule;

import java.util.ArrayList;
import java.util.List;

public record DefaultJournalPreferenceWeightRangeRule(double min, double max) implements DefaultJournalPreferenceRule {
    @Override
    public List<String> check(DefaultJournalPreference item) {
        double value = item.getWeight();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("weight %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
