package com.acme.finance.spendctl.policybreach.review;

import java.util.Map;

public record TitleSeasonalPolicyBreachReviewAdjuster(
        Map<String, Double> factors) implements SeasonalPolicyBreachReviewFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(SeasonalPolicyBreachReview item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
