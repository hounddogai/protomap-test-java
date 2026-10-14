package com.acme.finance.closeops.reconciliation.threshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalReconciliationThresholdAdjuster(
        double step) implements GlobalReconciliationThresholdModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalReconciliationThreshold item, double value) {
        return Numbers.roundTo(value, step);
    }
}
