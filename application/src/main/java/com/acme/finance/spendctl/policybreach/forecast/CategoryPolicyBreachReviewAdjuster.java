package com.acme.finance.spendctl.policybreach.forecast;

import java.util.Map;

public record CategoryPolicyBreachReviewAdjuster(Map<String, Double> factors) implements PolicyBreachReviewStep {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(PolicyBreachReview item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
