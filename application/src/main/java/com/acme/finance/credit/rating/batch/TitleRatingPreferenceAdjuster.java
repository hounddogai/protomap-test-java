package com.acme.finance.credit.rating.batch;

import java.util.Map;

public record TitleRatingPreferenceAdjuster(Map<String, Double> factors) implements RatingPreferenceStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(RatingPreference item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
