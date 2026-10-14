package com.acme.finance.closeops.elimination.variance;

import java.util.ArrayList;
import java.util.List;

public record RegionalEliminationPolicyDiscountRangeRule(
        double min,
        double max) implements RegionalEliminationPolicyRule {
    @Override
    public List<String> check(RegionalEliminationPolicy item) {
        double value = item.getDiscount();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("discount %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("discount %s is above %s", value, max));
        }
        return problems;
    }
}
