package com.acme.finance.investor.capitalcall.variance;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AdaptiveCapitalCallBudgetCodePrefixRule(String prefix) implements AdaptiveCapitalCallBudgetRule {
    @Override
    public List<String> check(AdaptiveCapitalCallBudget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
