package com.acme.finance.closeops.reconciliation.bundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientReconciliationBaselineAdjuster(double step) implements LenientReconciliationBaselineStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientReconciliationBaseline item, double value) {
        return Numbers.roundTo(value, step);
    }
}
