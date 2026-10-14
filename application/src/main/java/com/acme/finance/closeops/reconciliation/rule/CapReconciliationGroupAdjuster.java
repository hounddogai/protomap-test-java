package com.acme.finance.closeops.reconciliation.rule;

public record CapReconciliationGroupAdjuster(double cap) implements ReconciliationGroupAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ReconciliationGroup item, double value) {
        return Math.min(value, cap);
    }
}
