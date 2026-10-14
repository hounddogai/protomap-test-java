package com.acme.finance.spendctl.spendlimit.estimate;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitMetricRequiredCodeRule(String message) implements SpendLimitMetricRule {
    @Override
    public List<String> check(SpendLimitMetric item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
