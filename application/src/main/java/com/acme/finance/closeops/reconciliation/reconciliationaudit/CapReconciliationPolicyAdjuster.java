package com.acme.finance.closeops.reconciliation.reconciliationaudit;

public record CapReconciliationPolicyAdjuster(double cap) implements ReconciliationPolicyFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ReconciliationPolicy item, double value) {
        return Math.min(value, cap);
    }
}
