package com.acme.finance.spendctl.policybreach.metric;

import java.util.ArrayList;
import java.util.List;

public record RollingPolicyBreachMetricRequiredTitleRule(String message) implements RollingPolicyBreachMetricRule {
    @Override
    public List<String> check(RollingPolicyBreachMetric item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
