package com.acme.finance.closeops.reconciliation.adjustment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackReconciliationAdjustmentAdjuster(
        double step) implements FallbackReconciliationAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackReconciliationAdjustment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
