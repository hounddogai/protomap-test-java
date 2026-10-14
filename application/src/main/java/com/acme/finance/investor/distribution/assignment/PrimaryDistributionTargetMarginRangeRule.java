package com.acme.finance.investor.distribution.assignment;

import java.util.ArrayList;
import java.util.List;

public record PrimaryDistributionTargetMarginRangeRule(
        double min,
        double max) implements PrimaryDistributionTargetRule {
    @Override
    public List<String> check(PrimaryDistributionTarget item) {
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
