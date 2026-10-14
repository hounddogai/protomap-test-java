package com.acme.finance.closeops.reconciliation.budget;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ReconciliationBudgetCodePrefixRule(String prefix) implements ReconciliationBudgetRule {
    @Override
    public List<String> check(ReconciliationBudget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
