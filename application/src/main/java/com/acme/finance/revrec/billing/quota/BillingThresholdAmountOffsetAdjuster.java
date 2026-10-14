package com.acme.finance.revrec.billing.quota;

public record BillingThresholdAmountOffsetAdjuster(double weight) implements BillingThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(BillingThreshold item, double value) {
        return value + item.getAmount() * weight;
    }
}
