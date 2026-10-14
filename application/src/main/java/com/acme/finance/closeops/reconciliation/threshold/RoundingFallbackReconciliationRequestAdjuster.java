package com.acme.finance.closeops.reconciliation.threshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackReconciliationRequestAdjuster(
        double step) implements FallbackReconciliationRequestFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackReconciliationRequest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
