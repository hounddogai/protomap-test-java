package com.acme.finance.credit.rating.entry;

import java.util.Map;

public record SourceRatingSegmentAdjuster(Map<String, Double> factors) implements RatingSegmentAdjuster {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(RatingSegment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
