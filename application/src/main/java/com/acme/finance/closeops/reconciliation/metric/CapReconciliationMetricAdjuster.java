package com.acme.finance.closeops.reconciliation.metric;

public record CapReconciliationMetricAdjuster(double cap) implements ReconciliationMetricStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ReconciliationMetric item, double value) {
        return Math.min(value, cap);
    }
}
