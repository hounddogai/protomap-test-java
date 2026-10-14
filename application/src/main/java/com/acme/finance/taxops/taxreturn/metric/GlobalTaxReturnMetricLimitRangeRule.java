package com.acme.finance.taxops.taxreturn.metric;

import java.util.ArrayList;
import java.util.List;

public record GlobalTaxReturnMetricLimitRangeRule(int min, int max) implements GlobalTaxReturnMetricRule {
    @Override
    public List<String> check(GlobalTaxReturnMetric item) {
        int value = item.getLimit();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("limit %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("limit %s is above %s", value, max));
        }
        return problems;
    }
}
