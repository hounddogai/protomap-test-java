package com.acme.finance.spendctl.policybreach.breachmetric;

import java.util.ArrayList;
import java.util.List;

public record WeightedPolicyBreachMetricActiveGuardRule(double limit) implements WeightedPolicyBreachMetricRule {
    @Override
    public List<String> check(WeightedPolicyBreachMetric item) {
        if (item.isActive() && item.getWeight() > limit) {
            return new ArrayList<>(List.of(
                    String.format("weight %s exceeds %s while active", item.getWeight(), limit)));
        }
        return new ArrayList<>();
    }
}
