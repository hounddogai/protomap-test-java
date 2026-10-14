package com.acme.finance.spendctl.spendlimit.budget;

import java.util.ArrayList;
import java.util.List;

public record GlobalSpendLimitMetricUpdatedAtRangeRule(int min, int max) implements GlobalSpendLimitMetricRule {
    @Override
    public List<String> check(GlobalSpendLimitMetric item) {
        int value = item.getUpdatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("updated at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("updated at %s is above %s", value, max));
        }
        return problems;
    }
}
