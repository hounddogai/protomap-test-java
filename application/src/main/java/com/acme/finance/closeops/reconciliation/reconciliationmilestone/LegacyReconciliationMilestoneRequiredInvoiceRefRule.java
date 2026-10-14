package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import java.util.ArrayList;
import java.util.List;

public record LegacyReconciliationMilestoneRequiredInvoiceRefRule(
        String message) implements LegacyReconciliationMilestoneRule {
    @Override
    public List<String> check(LegacyReconciliationMilestone item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
