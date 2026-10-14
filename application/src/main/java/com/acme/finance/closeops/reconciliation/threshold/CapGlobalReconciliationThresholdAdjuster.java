package com.acme.finance.closeops.reconciliation.threshold;

public record CapGlobalReconciliationThresholdAdjuster(double cap) implements GlobalReconciliationThresholdModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(GlobalReconciliationThreshold item, double value) {
        return Math.min(value, cap);
    }
}
