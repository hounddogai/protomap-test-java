package com.acme.finance.closeops.consolidation.rule;

import java.util.ArrayList;
import java.util.List;

public record FallbackConsolidationTargetBudgetRangeRule(
        double min,
        double max) implements FallbackConsolidationTargetRule {
    @Override
    public List<String> check(FallbackConsolidationTarget item) {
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
