package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import java.util.Map;

public record NameScheduledReconciliationAuditAdjuster(
        Map<String, Double> factors) implements ScheduledReconciliationAuditStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(ScheduledReconciliationAudit item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
