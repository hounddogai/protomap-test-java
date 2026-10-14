package com.acme.finance.leasing.renewal.review;

import java.util.Map;

public record TitleRenewalReviewAdjuster(Map<String, Double> factors) implements RenewalReviewModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(RenewalReview item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
