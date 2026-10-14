package com.acme.finance.spendctl.policybreach.metric;

import java.util.ArrayList;
import java.util.List;

public record RollingPolicyBreachMetricTitleLengthRule(int maxLength) implements RollingPolicyBreachMetricRule {
    @Override
    public List<String> check(RollingPolicyBreachMetric item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
