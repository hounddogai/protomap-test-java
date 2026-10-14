package com.acme.finance.spendctl.purchasecard.weightedcardtier;

public record WeightedPurchaseCardTierAttemptsOffsetAdjuster(double weight) implements WeightedPurchaseCardTierStep {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(WeightedPurchaseCardTier item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
