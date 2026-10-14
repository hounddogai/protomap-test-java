package com.acme.finance.credit.rating.target;

import java.util.Map;

public record LabelRatingTargetAdjuster(Map<String, Double> factors) implements RatingTargetStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(RatingTarget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
