package com.acme.finance.closeops.reconciliation.cycle;

public record PercentLenientReconciliationSummaryAdjuster(
        double percent) implements LenientReconciliationSummaryFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientReconciliationSummary item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
