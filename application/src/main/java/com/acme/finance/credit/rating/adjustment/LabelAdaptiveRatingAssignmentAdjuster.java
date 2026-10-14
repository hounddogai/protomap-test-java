package com.acme.finance.credit.rating.adjustment;

import java.util.Map;

public record LabelAdaptiveRatingAssignmentAdjuster(
        Map<String, Double> factors) implements AdaptiveRatingAssignmentStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(AdaptiveRatingAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
