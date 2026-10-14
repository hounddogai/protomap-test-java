package com.acme.finance.closeops.reconciliation.milestone;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationMilestoneRequiredCategoryRule(String message) implements ReconciliationMilestoneRule {
    @Override
    public List<String> check(ReconciliationMilestone item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
