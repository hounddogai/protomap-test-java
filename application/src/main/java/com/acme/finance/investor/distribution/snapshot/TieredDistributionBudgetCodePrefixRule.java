package com.acme.finance.investor.distribution.snapshot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TieredDistributionBudgetCodePrefixRule(String prefix) implements TieredDistributionBudgetRule {
    @Override
    public List<String> check(TieredDistributionBudget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
