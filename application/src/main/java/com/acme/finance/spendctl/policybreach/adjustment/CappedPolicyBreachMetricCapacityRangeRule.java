package com.acme.finance.spendctl.policybreach.adjustment;

import java.util.ArrayList;
import java.util.List;

public record CappedPolicyBreachMetricCapacityRangeRule(int min, int max) implements CappedPolicyBreachMetricRule {
    @Override
    public List<String> check(CappedPolicyBreachMetric item) {
        int value = item.getCapacity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("capacity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
