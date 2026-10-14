package com.acme.finance.credit.rating.threshold;

import java.util.Map;

public record LocaleRatingAssignmentAdjuster(Map<String, Double> factors) implements RatingAssignmentModifier {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(RatingAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
