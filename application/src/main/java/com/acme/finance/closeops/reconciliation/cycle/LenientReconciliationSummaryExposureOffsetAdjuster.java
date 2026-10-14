package com.acme.finance.closeops.reconciliation.cycle;

public record LenientReconciliationSummaryExposureOffsetAdjuster(
        double weight) implements LenientReconciliationSummaryFactor {
    @Override
    public String describe() {
        return String.format("plus exposure times %s", weight);
    }

    @Override
    public double adjust(LenientReconciliationSummary item, double value) {
        return value + item.getExposure() * weight;
    }
}
