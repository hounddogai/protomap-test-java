package com.acme.finance.spendctl.purchasecard.policy;

public record GlobalPurchaseCardMetricDurationMinutesOffsetAdjuster(
        double weight) implements GlobalPurchaseCardMetricFactor {
    @Override
    public String describe() {
        return String.format("plus duration minutes times %s", weight);
    }

    @Override
    public double adjust(GlobalPurchaseCardMetric item, double value) {
        return value + (double) item.getDurationMinutes() * weight;
    }
}
