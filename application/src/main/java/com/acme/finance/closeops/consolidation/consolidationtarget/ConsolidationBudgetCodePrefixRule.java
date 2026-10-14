package com.acme.finance.closeops.consolidation.consolidationtarget;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ConsolidationBudgetCodePrefixRule(String prefix) implements ConsolidationBudgetRule {
    @Override
    public List<String> check(ConsolidationBudget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
