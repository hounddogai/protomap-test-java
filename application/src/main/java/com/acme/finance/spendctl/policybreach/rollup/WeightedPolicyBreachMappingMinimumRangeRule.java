package com.acme.finance.spendctl.policybreach.rollup;

import java.util.ArrayList;
import java.util.List;

public record WeightedPolicyBreachMappingMinimumRangeRule(
        double min,
        double max) implements WeightedPolicyBreachMappingRule {
    @Override
    public List<String> check(WeightedPolicyBreachMapping item) {
        double value = item.getMinimum();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("minimum %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("minimum %s is above %s", value, max));
        }
        return problems;
    }
}
