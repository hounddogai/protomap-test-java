package com.acme.finance.fpna.scenario.milestone;

import java.util.ArrayList;
import java.util.List;

public record RollingScenarioMilestoneBudgetRangeRule(double min, double max) implements RollingScenarioMilestoneRule {
    @Override
    public List<String> check(RollingScenarioMilestone item) {
        double value = item.getBudget();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("budget %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
