package com.acme.finance.closeops.elimination.rule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record EliminationPlanCodePrefixRule(String prefix) implements EliminationPlanRule {
    @Override
    public List<String> check(EliminationPlan item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
