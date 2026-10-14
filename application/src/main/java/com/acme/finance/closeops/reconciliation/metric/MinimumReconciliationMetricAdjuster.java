package com.acme.finance.closeops.reconciliation.metric;

public record MinimumReconciliationMetricAdjuster(double minimum) implements ReconciliationMetricStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ReconciliationMetric item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
