package com.acme.finance.closeops.reconciliation.threshold;

public record GlobalReconciliationThresholdGraceDaysOffsetAdjuster(
        double weight) implements GlobalReconciliationThresholdModifier {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(GlobalReconciliationThreshold item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
