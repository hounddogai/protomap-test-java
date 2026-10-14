package com.acme.finance.credit.rating.threshold;

import java.util.Map;

public record CountryRatingThresholdAdjuster(Map<String, Double> factors) implements RatingThresholdStep {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(RatingThreshold item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
