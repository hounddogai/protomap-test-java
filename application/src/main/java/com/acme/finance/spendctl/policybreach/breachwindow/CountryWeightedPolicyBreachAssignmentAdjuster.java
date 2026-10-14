package com.acme.finance.spendctl.policybreach.breachwindow;

import java.util.Map;

public record CountryWeightedPolicyBreachAssignmentAdjuster(
        Map<String, Double> factors) implements WeightedPolicyBreachAssignmentStep {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(WeightedPolicyBreachAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
