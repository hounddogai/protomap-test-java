package com.acme.finance.closeops.reconciliation.milestone;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationMilestoneRequiredCodeRule(String message) implements ReconciliationMilestoneRule {
    @Override
    public List<String> check(ReconciliationMilestone item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
