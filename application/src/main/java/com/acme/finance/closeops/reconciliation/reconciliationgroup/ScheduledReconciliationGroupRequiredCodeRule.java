package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import java.util.ArrayList;
import java.util.List;

public record ScheduledReconciliationGroupRequiredCodeRule(String message) implements ScheduledReconciliationGroupRule {
    @Override
    public List<String> check(ScheduledReconciliationGroup item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
