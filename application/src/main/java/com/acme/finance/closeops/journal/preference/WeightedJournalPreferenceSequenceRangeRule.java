package com.acme.finance.closeops.journal.preference;

import java.util.ArrayList;
import java.util.List;

public record WeightedJournalPreferenceSequenceRangeRule(int min, int max) implements WeightedJournalPreferenceRule {
    @Override
    public List<String> check(WeightedJournalPreference item) {
        int value = item.getSequence();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("sequence %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("sequence %s is above %s", value, max));
        }
        return problems;
    }
}
