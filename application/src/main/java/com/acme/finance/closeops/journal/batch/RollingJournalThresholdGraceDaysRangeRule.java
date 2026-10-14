package com.acme.finance.closeops.journal.batch;

import java.util.ArrayList;
import java.util.List;

public record RollingJournalThresholdGraceDaysRangeRule(int min, int max) implements RollingJournalThresholdRule {
    @Override
    public List<String> check(RollingJournalThreshold item) {
        int value = item.getGraceDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("grace days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("grace days %s is above %s", value, max));
        }
        return problems;
    }
}
