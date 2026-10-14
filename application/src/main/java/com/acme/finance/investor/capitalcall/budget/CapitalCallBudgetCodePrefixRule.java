package com.acme.finance.investor.capitalcall.budget;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CapitalCallBudgetCodePrefixRule(String prefix) implements CapitalCallBudgetRule {
    @Override
    public List<String> check(CapitalCallBudget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
