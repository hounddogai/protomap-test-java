package com.acme.finance.closeops.journal.preference;

import java.util.ArrayList;
import java.util.List;

public record WeightedJournalPreferenceTenorDaysRangeRule(int min, int max) implements WeightedJournalPreferenceRule {
    @Override
    public List<String> check(WeightedJournalPreference item) {
        int value = item.getTenorDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("tenor days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("tenor days %s is above %s", value, max));
        }
        return problems;
    }
}
