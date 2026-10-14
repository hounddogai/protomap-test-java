package com.acme.finance.spendctl.purchasecard.assignment;

public record PercentWeightedPurchaseCardRecordAdjuster(double percent) implements WeightedPurchaseCardRecordModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WeightedPurchaseCardRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
