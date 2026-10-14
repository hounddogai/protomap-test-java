package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedPurchaseCardTierAdjuster(double step) implements WeightedPurchaseCardTierStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedPurchaseCardTier item, double value) {
        return Numbers.roundTo(value, step);
    }
}
