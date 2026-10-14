package com.acme.finance.credit.limitbreach.breachbundle;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachBudgetExpiresAtRangeRule(int min, int max) implements LimitBreachBudgetRule {
    @Override
    public List<String> check(LimitBreachBudget item) {
        int value = item.getExpiresAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("expires at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
