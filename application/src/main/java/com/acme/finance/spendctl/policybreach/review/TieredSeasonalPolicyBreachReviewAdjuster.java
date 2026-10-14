package com.acme.finance.spendctl.policybreach.review;

import java.util.List;

public record TieredSeasonalPolicyBreachReviewAdjuster(
        List<Double> bounds,
        List<Double> rates) implements SeasonalPolicyBreachReviewFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SeasonalPolicyBreachReview item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
