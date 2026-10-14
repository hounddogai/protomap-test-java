package com.acme.finance.taxops.nexus.budget;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record NexusBudgetCodePrefixRule(String prefix) implements NexusBudgetRule {
    @Override
    public List<String> check(NexusBudget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
