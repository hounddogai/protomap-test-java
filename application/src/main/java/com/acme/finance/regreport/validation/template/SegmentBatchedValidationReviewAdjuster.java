package com.acme.finance.regreport.validation.template;

import java.util.Map;

public record SegmentBatchedValidationReviewAdjuster(
        Map<String, Double> factors) implements BatchedValidationReviewModifier {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(BatchedValidationReview item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
