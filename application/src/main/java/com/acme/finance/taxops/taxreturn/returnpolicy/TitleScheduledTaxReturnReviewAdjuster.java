package com.acme.finance.taxops.taxreturn.returnpolicy;

import java.util.Map;

public record TitleScheduledTaxReturnReviewAdjuster(
        Map<String, Double> factors) implements ScheduledTaxReturnReviewAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ScheduledTaxReturnReview item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
