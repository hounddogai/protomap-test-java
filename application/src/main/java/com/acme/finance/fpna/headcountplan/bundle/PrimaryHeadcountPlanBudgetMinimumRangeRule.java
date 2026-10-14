package com.acme.finance.fpna.headcountplan.bundle;

import java.util.ArrayList;
import java.util.List;

public record PrimaryHeadcountPlanBudgetMinimumRangeRule(
        double min,
        double max) implements PrimaryHeadcountPlanBudgetRule {
    @Override
    public List<String> check(PrimaryHeadcountPlanBudget item) {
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
