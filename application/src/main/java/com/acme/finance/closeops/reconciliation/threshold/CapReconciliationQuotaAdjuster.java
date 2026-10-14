package com.acme.finance.closeops.reconciliation.threshold;

public record CapReconciliationQuotaAdjuster(double cap) implements ReconciliationQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ReconciliationQuota item, double value) {
        return Math.min(value, cap);
    }
}
