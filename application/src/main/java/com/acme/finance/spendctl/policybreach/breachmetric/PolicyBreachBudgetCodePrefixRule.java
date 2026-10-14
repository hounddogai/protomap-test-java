package com.acme.finance.spendctl.policybreach.breachmetric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PolicyBreachBudgetCodePrefixRule(String prefix) implements PolicyBreachBudgetRule {
    @Override
    public List<String> check(PolicyBreachBudget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
