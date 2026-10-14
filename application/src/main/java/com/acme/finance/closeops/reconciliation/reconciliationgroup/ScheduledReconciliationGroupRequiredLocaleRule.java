package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import java.util.ArrayList;
import java.util.List;

public record ScheduledReconciliationGroupRequiredLocaleRule(
        String message) implements ScheduledReconciliationGroupRule {
    @Override
    public List<String> check(ScheduledReconciliationGroup item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
