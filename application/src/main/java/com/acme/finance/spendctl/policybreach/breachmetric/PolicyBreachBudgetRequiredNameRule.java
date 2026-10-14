package com.acme.finance.spendctl.policybreach.breachmetric;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachBudgetRequiredNameRule(String message) implements PolicyBreachBudgetRule {
    @Override
    public List<String> check(PolicyBreachBudget item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
