package com.acme.finance.closeops.reconciliation.metric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingReconciliationMetricAdjuster(double step) implements ReconciliationMetricStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ReconciliationMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
