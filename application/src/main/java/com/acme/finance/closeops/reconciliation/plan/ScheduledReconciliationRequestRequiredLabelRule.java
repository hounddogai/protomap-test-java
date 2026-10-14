package com.acme.finance.closeops.reconciliation.plan;

import java.util.ArrayList;
import java.util.List;

public record ScheduledReconciliationRequestRequiredLabelRule(
        String message) implements ScheduledReconciliationRequestRule {
    @Override
    public List<String> check(ScheduledReconciliationRequest item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
