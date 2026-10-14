package com.acme.finance.credit.rating.target;

import java.util.Map;

public record LabelCappedRatingPlanAdjuster(Map<String, Double> factors) implements CappedRatingPlanStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(CappedRatingPlan item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
