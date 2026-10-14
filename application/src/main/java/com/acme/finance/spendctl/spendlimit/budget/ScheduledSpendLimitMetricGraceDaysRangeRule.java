package com.acme.finance.spendctl.spendlimit.budget;

import java.util.ArrayList;
import java.util.List;

public record ScheduledSpendLimitMetricGraceDaysRangeRule(int min, int max) implements ScheduledSpendLimitMetricRule {
    @Override
    public List<String> check(ScheduledSpendLimitMetric item) {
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
