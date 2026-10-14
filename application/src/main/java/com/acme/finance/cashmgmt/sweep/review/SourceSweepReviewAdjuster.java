package com.acme.finance.cashmgmt.sweep.review;

import java.util.Map;

public record SourceSweepReviewAdjuster(Map<String, Double> factors) implements SweepReviewFactor {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(SweepReview item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
