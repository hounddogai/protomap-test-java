package com.acme.finance.spendctl.spendlimit.budget;

import java.util.ArrayList;
import java.util.List;

public record GlobalSpendLimitMetricRequiredSourceRule(String message) implements GlobalSpendLimitMetricRule {
    @Override
    public List<String> check(GlobalSpendLimitMetric item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
