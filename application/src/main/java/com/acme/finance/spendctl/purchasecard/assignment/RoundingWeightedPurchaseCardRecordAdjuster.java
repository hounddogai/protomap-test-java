package com.acme.finance.spendctl.purchasecard.assignment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedPurchaseCardRecordAdjuster(double step) implements WeightedPurchaseCardRecordModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedPurchaseCardRecord item, double value) {
        return Numbers.roundTo(value, step);
    }
}
