package com.acme.finance.spendctl.purchasecard.weightedcardtier;

public record MinimumWeightedPurchaseCardTierAdjuster(double minimum) implements WeightedPurchaseCardTierStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedPurchaseCardTier item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
