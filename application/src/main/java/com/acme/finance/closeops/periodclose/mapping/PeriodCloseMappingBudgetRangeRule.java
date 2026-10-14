package com.acme.finance.closeops.periodclose.mapping;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseMappingBudgetRangeRule(double min, double max) implements PeriodCloseMappingRule {
    @Override
    public List<String> check(PeriodCloseMapping item) {
        double value = item.getBudget();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("budget %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
