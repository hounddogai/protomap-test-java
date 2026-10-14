package com.acme.finance.spendctl.purchasecard.policy;

public record CapGlobalPurchaseCardMetricAdjuster(double cap) implements GlobalPurchaseCardMetricFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(GlobalPurchaseCardMetric item, double value) {
        return Math.min(value, cap);
    }
}
