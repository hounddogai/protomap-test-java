package com.acme.finance.closeops.reconciliation.plan;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationPlanRequiredNameRule(String message) implements ReconciliationPlanRule {
    @Override
    public List<String> check(ReconciliationPlan item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
