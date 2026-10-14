package com.acme.finance.closeops.reconciliation.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingReconciliationVarianceAdjuster(double step) implements ReconciliationVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ReconciliationVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
