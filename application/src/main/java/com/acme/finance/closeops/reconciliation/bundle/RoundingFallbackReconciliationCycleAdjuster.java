package com.acme.finance.closeops.reconciliation.bundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackReconciliationCycleAdjuster(double step) implements FallbackReconciliationCycleModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackReconciliationCycle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
