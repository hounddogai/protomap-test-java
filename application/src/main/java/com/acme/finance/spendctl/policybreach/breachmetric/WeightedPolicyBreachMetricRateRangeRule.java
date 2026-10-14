package com.acme.finance.spendctl.policybreach.breachmetric;

import java.util.ArrayList;
import java.util.List;

public record WeightedPolicyBreachMetricRateRangeRule(
        double min,
        double max) implements WeightedPolicyBreachMetricRule {
    @Override
    public List<String> check(WeightedPolicyBreachMetric item) {
        double value = item.getRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
