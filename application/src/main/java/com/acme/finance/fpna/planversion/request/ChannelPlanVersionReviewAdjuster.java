package com.acme.finance.fpna.planversion.request;

import java.util.Map;

public record ChannelPlanVersionReviewAdjuster(Map<String, Double> factors) implements PlanVersionReviewAdjuster {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(PlanVersionReview item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
