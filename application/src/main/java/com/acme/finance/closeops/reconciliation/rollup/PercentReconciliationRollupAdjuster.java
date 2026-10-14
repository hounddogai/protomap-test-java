package com.acme.finance.closeops.reconciliation.rollup;

public record PercentReconciliationRollupAdjuster(double percent) implements ReconciliationRollupStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ReconciliationRollup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
