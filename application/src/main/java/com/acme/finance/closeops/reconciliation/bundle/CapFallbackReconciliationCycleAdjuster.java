package com.acme.finance.closeops.reconciliation.bundle;

public record CapFallbackReconciliationCycleAdjuster(double cap) implements FallbackReconciliationCycleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackReconciliationCycle item, double value) {
        return Math.min(value, cap);
    }
}
