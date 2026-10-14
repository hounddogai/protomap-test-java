package com.acme.finance.spendctl.purchasecard.review;

import java.util.Map;

public record LocaleSeasonalPurchaseCardReviewAdjuster(
        Map<String, Double> factors) implements SeasonalPurchaseCardReviewFactor {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(SeasonalPurchaseCardReview item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
