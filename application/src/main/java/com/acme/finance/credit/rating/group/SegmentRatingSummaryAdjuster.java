package com.acme.finance.credit.rating.group;

import java.util.Map;

public record SegmentRatingSummaryAdjuster(Map<String, Double> factors) implements RatingSummaryFactor {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(RatingSummary item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
