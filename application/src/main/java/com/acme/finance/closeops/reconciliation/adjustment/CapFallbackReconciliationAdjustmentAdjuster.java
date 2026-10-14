package com.acme.finance.closeops.reconciliation.adjustment;

public record CapFallbackReconciliationAdjustmentAdjuster(
        double cap) implements FallbackReconciliationAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackReconciliationAdjustment item, double value) {
        return Math.min(value, cap);
    }
}
