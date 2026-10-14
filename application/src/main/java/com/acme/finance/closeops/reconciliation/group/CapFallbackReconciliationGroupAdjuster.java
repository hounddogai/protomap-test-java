package com.acme.finance.closeops.reconciliation.group;

public record CapFallbackReconciliationGroupAdjuster(double cap) implements FallbackReconciliationGroupStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackReconciliationGroup item, double value) {
        return Math.min(value, cap);
    }
}
