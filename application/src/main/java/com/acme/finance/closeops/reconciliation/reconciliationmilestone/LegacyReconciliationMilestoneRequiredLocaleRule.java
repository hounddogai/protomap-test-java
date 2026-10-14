package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import java.util.ArrayList;
import java.util.List;

public record LegacyReconciliationMilestoneRequiredLocaleRule(
        String message) implements LegacyReconciliationMilestoneRule {
    @Override
    public List<String> check(LegacyReconciliationMilestone item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
