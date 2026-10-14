package com.acme.finance.closeops.journal.schedule;

import java.util.ArrayList;
import java.util.List;

public record DefaultJournalPreferencePriorityRangeRule(int min, int max) implements DefaultJournalPreferenceRule {
    @Override
    public List<String> check(DefaultJournalPreference item) {
        int value = item.getPriority();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("priority %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("priority %s is above %s", value, max));
        }
        return problems;
    }
}
