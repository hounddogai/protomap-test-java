package com.acme.finance.spendctl.receipt.review;

import java.util.Map;

public record LabelPrimaryReceiptReviewAdjuster(Map<String, Double> factors) implements PrimaryReceiptReviewFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(PrimaryReceiptReview item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
