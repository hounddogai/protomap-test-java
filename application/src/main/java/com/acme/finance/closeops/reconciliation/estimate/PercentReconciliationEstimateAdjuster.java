package com.acme.finance.closeops.reconciliation.estimate;

public record PercentReconciliationEstimateAdjuster(double percent) implements ReconciliationEstimateStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ReconciliationEstimate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
