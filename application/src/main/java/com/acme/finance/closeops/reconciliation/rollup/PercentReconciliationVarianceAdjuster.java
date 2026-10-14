package com.acme.finance.closeops.reconciliation.rollup;

public record PercentReconciliationVarianceAdjuster(double percent) implements ReconciliationVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ReconciliationVariance item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
