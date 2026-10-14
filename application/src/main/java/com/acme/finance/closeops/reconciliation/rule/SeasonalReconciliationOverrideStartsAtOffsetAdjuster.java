package com.acme.finance.closeops.reconciliation.rule;

public record SeasonalReconciliationOverrideStartsAtOffsetAdjuster(
        double weight) implements SeasonalReconciliationOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("plus starts at times %s", weight);
    }

    @Override
    public double adjust(SeasonalReconciliationOverride item, double value) {
        return value + (double) item.getStartsAt() * weight;
    }
}
