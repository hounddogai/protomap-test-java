package com.acme.finance.closeops.reconciliation.plan;

import java.util.ArrayList;
import java.util.List;

public record ScheduledReconciliationRequestRequiredTitleRule(
        String message) implements ScheduledReconciliationRequestRule {
    @Override
    public List<String> check(ScheduledReconciliationRequest item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
