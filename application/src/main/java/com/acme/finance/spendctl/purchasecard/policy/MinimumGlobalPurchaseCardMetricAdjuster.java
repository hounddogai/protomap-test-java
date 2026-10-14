package com.acme.finance.spendctl.purchasecard.policy;

public record MinimumGlobalPurchaseCardMetricAdjuster(double minimum) implements GlobalPurchaseCardMetricFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalPurchaseCardMetric item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
