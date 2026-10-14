package com.acme.finance.taxops.nexus.threshold;

import java.util.Map;

public record SegmentNexusReviewAdjuster(Map<String, Double> factors) implements NexusReviewStep {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(NexusReview item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
