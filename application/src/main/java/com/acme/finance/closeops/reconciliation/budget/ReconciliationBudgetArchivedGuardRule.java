package com.acme.finance.closeops.reconciliation.budget;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationBudgetArchivedGuardRule(int limit) implements ReconciliationBudgetRule {
    @Override
    public List<String> check(ReconciliationBudget item) {
        if (item.isArchived() && item.getEndsAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("ends at %s exceeds %s while archived", item.getEndsAt(), limit)));
        }
        return new ArrayList<>();
    }
}
