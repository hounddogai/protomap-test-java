package com.acme.finance.closeops.elimination.rule;

import java.util.ArrayList;
import java.util.List;

public record EliminationPlanVersionRangeRule(int min, int max) implements EliminationPlanRule {
    @Override
    public List<String> check(EliminationPlan item) {
        int value = item.getVersion();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("version %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("version %s is above %s", value, max));
        }
        return problems;
    }
}
