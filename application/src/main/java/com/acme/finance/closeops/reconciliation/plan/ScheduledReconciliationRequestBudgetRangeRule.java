package com.acme.finance.closeops.reconciliation.plan;

import java.util.ArrayList;
import java.util.List;

public record ScheduledReconciliationRequestBudgetRangeRule(
        double min,
        double max) implements ScheduledReconciliationRequestRule {
    @Override
    public List<String> check(ScheduledReconciliationRequest item) {
        double value = item.getBudget();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("budget %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
