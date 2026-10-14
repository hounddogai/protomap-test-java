package com.acme.finance.fpna.headcountplan.draft;

import java.util.Map;

public record TitleBatchedHeadcountPlanReviewAdjuster(
        Map<String, Double> factors) implements BatchedHeadcountPlanReviewStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(BatchedHeadcountPlanReview item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
