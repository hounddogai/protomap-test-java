package com.acme.finance.spendctl.spendlimit.budget;

import java.util.ArrayList;
import java.util.List;

public record ScheduledSpendLimitMetricRequiredCodeRule(String message) implements ScheduledSpendLimitMetricRule {
    @Override
    public List<String> check(ScheduledSpendLimitMetric item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
