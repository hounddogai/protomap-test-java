package com.acme.finance.closeops.reconciliation.rollup;

public record PercentReconciliationBaselineAdjuster(double percent) implements ReconciliationBaselineAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ReconciliationBaseline item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
