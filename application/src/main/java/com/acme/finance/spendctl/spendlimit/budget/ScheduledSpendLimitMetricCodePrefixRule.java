package com.acme.finance.spendctl.spendlimit.budget;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScheduledSpendLimitMetricCodePrefixRule(String prefix) implements ScheduledSpendLimitMetricRule {
    @Override
    public List<String> check(ScheduledSpendLimitMetric item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
