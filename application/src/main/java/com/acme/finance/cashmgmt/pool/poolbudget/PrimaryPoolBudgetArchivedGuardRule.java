package com.acme.finance.cashmgmt.pool.poolbudget;

import java.util.ArrayList;
import java.util.List;

public record PrimaryPoolBudgetArchivedGuardRule(double limit) implements PrimaryPoolBudgetRule {
    @Override
    public List<String> check(PrimaryPoolBudget item) {
        if (item.isArchived() && item.getRatio() > limit) {
            return new ArrayList<>(List.of(
                    String.format("ratio %s exceeds %s while archived", item.getRatio(), limit)));
        }
        return new ArrayList<>();
    }
}
