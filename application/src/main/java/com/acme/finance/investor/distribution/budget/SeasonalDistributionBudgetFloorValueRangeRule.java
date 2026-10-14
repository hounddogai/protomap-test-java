package com.acme.finance.investor.distribution.budget;

import java.util.ArrayList;
import java.util.List;

public record SeasonalDistributionBudgetFloorValueRangeRule(
        double min,
        double max) implements SeasonalDistributionBudgetRule {
    @Override
    public List<String> check(SeasonalDistributionBudget item) {
        double value = item.getFloorValue();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("floor value %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("floor value %s is above %s", value, max));
        }
        return problems;
    }
}
