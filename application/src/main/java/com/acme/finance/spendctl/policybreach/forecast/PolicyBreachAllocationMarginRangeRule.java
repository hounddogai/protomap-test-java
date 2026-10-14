package com.acme.finance.spendctl.policybreach.forecast;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachAllocationMarginRangeRule(double min, double max) implements PolicyBreachAllocationRule {
    @Override
    public List<String> check(PolicyBreachAllocation item) {
        double value = item.getMargin();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("margin %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("margin %s is above %s", value, max));
        }
        return problems;
    }
}
