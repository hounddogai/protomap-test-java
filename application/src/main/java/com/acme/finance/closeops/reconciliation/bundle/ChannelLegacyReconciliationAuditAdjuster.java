package com.acme.finance.closeops.reconciliation.bundle;

import java.util.Map;

public record ChannelLegacyReconciliationAuditAdjuster(
        Map<String, Double> factors) implements LegacyReconciliationAuditFactor {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(LegacyReconciliationAudit item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
