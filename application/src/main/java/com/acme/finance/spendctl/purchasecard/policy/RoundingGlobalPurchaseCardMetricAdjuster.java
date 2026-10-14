package com.acme.finance.spendctl.purchasecard.policy;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalPurchaseCardMetricAdjuster(double step) implements GlobalPurchaseCardMetricFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalPurchaseCardMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
