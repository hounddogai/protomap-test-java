package com.acme.finance.closeops.reconciliation.estimate;

public record CapReconciliationEstimateAdjuster(double cap) implements ReconciliationEstimateStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ReconciliationEstimate item, double value) {
        return Math.min(value, cap);
    }
}
