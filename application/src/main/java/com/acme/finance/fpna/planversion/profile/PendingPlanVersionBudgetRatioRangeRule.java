package com.acme.finance.fpna.planversion.profile;

import java.util.ArrayList;
import java.util.List;

public record PendingPlanVersionBudgetRatioRangeRule(double min, double max) implements PendingPlanVersionBudgetRule {
    @Override
    public List<String> check(PendingPlanVersionBudget item) {
        double value = item.getRatio();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ratio %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ratio %s is above %s", value, max));
        }
        return problems;
    }
}
