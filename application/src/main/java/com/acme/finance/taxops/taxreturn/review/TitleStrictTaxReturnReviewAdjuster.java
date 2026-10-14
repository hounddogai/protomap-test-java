package com.acme.finance.taxops.taxreturn.review;

import java.util.Map;

public record TitleStrictTaxReturnReviewAdjuster(Map<String, Double> factors) implements StrictTaxReturnReviewAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(StrictTaxReturnReview item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
