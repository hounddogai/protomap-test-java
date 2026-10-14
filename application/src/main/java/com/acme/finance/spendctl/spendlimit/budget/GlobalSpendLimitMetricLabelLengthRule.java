package com.acme.finance.spendctl.spendlimit.budget;

import java.util.ArrayList;
import java.util.List;

public record GlobalSpendLimitMetricLabelLengthRule(int maxLength) implements GlobalSpendLimitMetricRule {
    @Override
    public List<String> check(GlobalSpendLimitMetric item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
