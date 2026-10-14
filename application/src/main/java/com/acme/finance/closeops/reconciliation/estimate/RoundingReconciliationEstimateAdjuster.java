package com.acme.finance.closeops.reconciliation.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingReconciliationEstimateAdjuster(double step) implements ReconciliationEstimateStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ReconciliationEstimate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
