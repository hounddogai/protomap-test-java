package com.acme.finance.spendctl.policybreach.review;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachAssignmentRateRangeRule(double min, double max) implements PolicyBreachAssignmentRule {
    @Override
    public List<String> check(PolicyBreachAssignment item) {
        double value = item.getRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("rate %s is above %s", value, max));
        }
        return problems;
    }
}
