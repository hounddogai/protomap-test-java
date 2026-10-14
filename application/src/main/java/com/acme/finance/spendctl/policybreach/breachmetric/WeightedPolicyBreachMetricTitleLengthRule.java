package com.acme.finance.spendctl.policybreach.breachmetric;

import java.util.ArrayList;
import java.util.List;

public record WeightedPolicyBreachMetricTitleLengthRule(int maxLength) implements WeightedPolicyBreachMetricRule {
    @Override
    public List<String> check(WeightedPolicyBreachMetric item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
