package com.acme.finance.investor.nav.budget;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record NavBudgetCodePrefixRule(String prefix) implements NavBudgetRule {
    @Override
    public List<String> check(NavBudget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
