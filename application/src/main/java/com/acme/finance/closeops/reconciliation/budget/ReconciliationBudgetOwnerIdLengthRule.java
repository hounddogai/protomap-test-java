package com.acme.finance.closeops.reconciliation.budget;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationBudgetOwnerIdLengthRule(int maxLength) implements ReconciliationBudgetRule {
    @Override
    public List<String> check(ReconciliationBudget item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
