package com.acme.finance.revrec.schedule.rule;

import java.util.ArrayList;
import java.util.List;

public record CappedScheduleSummaryGraceDaysRangeRule(int min, int max) implements CappedScheduleSummaryRule {
    @Override
    public List<String> check(CappedScheduleSummary item) {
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
