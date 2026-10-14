package com.acme.finance.closeops.reconciliation.adjustment;

public record MinimumFallbackReconciliationAdjustmentAdjuster(
        double minimum) implements FallbackReconciliationAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackReconciliationAdjustment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
