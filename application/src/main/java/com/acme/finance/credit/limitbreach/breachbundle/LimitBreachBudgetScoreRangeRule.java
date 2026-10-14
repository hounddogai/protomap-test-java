package com.acme.finance.credit.limitbreach.breachbundle;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachBudgetScoreRangeRule(double min, double max) implements LimitBreachBudgetRule {
    @Override
    public List<String> check(LimitBreachBudget item) {
        double value = item.getScore();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("score %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
