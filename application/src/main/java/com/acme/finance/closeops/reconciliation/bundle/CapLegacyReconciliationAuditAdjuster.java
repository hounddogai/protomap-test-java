package com.acme.finance.closeops.reconciliation.bundle;

public record CapLegacyReconciliationAuditAdjuster(double cap) implements LegacyReconciliationAuditFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyReconciliationAudit item, double value) {
        return Math.min(value, cap);
    }
}
