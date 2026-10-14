package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import java.util.ArrayList;
import java.util.List;

public record LegacyReconciliationMilestoneLocaleLengthRule(
        int maxLength) implements LegacyReconciliationMilestoneRule {
    @Override
    public List<String> check(LegacyReconciliationMilestone item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
