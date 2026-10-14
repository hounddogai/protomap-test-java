package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import java.util.Map;

public record CountryWeightedPurchaseCardTierAdjuster(
        Map<String, Double> factors) implements WeightedPurchaseCardTierStep {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(WeightedPurchaseCardTier item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
