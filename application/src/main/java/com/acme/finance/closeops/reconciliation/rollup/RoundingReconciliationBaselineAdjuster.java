package com.acme.finance.closeops.reconciliation.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingReconciliationBaselineAdjuster(double step) implements ReconciliationBaselineAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ReconciliationBaseline item, double value) {
        return Numbers.roundTo(value, step);
    }
}
