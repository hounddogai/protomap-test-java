package com.acme.finance.spendctl.policybreach.metric;

import java.util.ArrayList;
import java.util.List;

public record RollingPolicyBreachMetricRequiredGlAccountRule(String message) implements RollingPolicyBreachMetricRule {
    @Override
    public List<String> check(RollingPolicyBreachMetric item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
