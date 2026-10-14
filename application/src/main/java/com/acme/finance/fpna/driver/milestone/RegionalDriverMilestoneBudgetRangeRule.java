package com.acme.finance.fpna.driver.milestone;

import java.util.ArrayList;
import java.util.List;

public record RegionalDriverMilestoneBudgetRangeRule(double min, double max) implements RegionalDriverMilestoneRule {
    @Override
    public List<String> check(RegionalDriverMilestone item) {
        double value = item.getBudget();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("budget %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("budget %s is above %s", value, max));
        }
        return problems;
    }
}
