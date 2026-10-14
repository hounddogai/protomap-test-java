package com.acme.finance.investor.fund.fundmetric;

import java.util.ArrayList;
import java.util.List;

public record LegacyFundMetricQuantityRangeRule(int min, int max) implements LegacyFundMetricRule {
    @Override
    public List<String> check(LegacyFundMetric item) {
        int value = item.getQuantity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("quantity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("quantity %s is above %s", value, max));
        }
        return problems;
    }
}
