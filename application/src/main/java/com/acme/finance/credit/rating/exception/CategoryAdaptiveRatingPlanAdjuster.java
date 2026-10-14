package com.acme.finance.credit.rating.exception;

import java.util.Map;

public record CategoryAdaptiveRatingPlanAdjuster(Map<String, Double> factors) implements AdaptiveRatingPlanModifier {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(AdaptiveRatingPlan item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
