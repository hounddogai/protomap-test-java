package com.acme.finance.closeops.reconciliation.budget;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationBudgetRequiredTitleRule(String message) implements ReconciliationBudgetRule {
    @Override
    public List<String> check(ReconciliationBudget item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
