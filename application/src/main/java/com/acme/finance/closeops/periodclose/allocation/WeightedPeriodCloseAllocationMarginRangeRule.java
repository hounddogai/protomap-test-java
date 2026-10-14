package com.acme.finance.closeops.periodclose.allocation;

import java.util.ArrayList;
import java.util.List;

public record WeightedPeriodCloseAllocationMarginRangeRule(
        double min,
        double max) implements WeightedPeriodCloseAllocationRule {
    @Override
    public List<String> check(WeightedPeriodCloseAllocation item) {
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
