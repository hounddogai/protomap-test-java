package com.acme.finance.credit.rating.budget;

import java.util.Map;

public record RegionRatingBudgetAdjuster(Map<String, Double> factors) implements RatingBudgetFactor {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(RatingBudget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
