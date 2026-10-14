package com.acme.finance.spendctl.spendlimit.budget;

import java.util.ArrayList;
import java.util.List;

public record ScheduledSpendLimitMetricTitleLengthRule(int maxLength) implements ScheduledSpendLimitMetricRule {
    @Override
    public List<String> check(ScheduledSpendLimitMetric item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
