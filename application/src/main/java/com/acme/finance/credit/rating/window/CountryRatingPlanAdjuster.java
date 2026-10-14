package com.acme.finance.credit.rating.window;

import java.util.Map;

public record CountryRatingPlanAdjuster(Map<String, Double> factors) implements RatingPlanAdjuster {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(RatingPlan item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
