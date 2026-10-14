package com.acme.finance.investor.nav.batch;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ManualNavBudgetCodePrefixRule(String prefix) implements ManualNavBudgetRule {
    @Override
    public List<String> check(ManualNavBudget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
