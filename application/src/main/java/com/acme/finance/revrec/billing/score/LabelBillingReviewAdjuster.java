package com.acme.finance.revrec.billing.score;

import java.util.Map;

public record LabelBillingReviewAdjuster(Map<String, Double> factors) implements BillingReviewAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(BillingReview item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
