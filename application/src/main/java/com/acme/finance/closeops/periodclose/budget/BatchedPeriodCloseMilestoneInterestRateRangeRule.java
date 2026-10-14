package com.acme.finance.closeops.periodclose.budget;

import java.util.ArrayList;
import java.util.List;

public record BatchedPeriodCloseMilestoneInterestRateRangeRule(
        double min,
        double max) implements BatchedPeriodCloseMilestoneRule {
    @Override
    public List<String> check(BatchedPeriodCloseMilestone item) {
        double value = item.getInterestRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("interest rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("interest rate %s is above %s", value, max));
        }
        return problems;
    }
}
