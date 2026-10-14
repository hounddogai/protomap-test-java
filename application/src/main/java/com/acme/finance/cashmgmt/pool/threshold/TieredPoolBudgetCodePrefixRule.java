package com.acme.finance.cashmgmt.pool.threshold;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TieredPoolBudgetCodePrefixRule(String prefix) implements TieredPoolBudgetRule {
    @Override
    public List<String> check(TieredPoolBudget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
