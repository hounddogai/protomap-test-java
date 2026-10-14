package com.acme.finance.closeops.journal.schedule;

import java.util.ArrayList;
import java.util.List;

public record SeasonalJournalScheduleRetriesRangeRule(int min, int max) implements SeasonalJournalScheduleRule {
    @Override
    public List<String> check(SeasonalJournalSchedule item) {
        int value = item.getRetries();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("retries %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("retries %s is above %s", value, max));
        }
        return problems;
    }
}
