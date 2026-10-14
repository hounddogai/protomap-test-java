package com.acme.finance.cashmgmt.sweep.review;

import java.util.Map;

public record SourceSweepSegmentAdjuster(Map<String, Double> factors) implements SweepSegmentModifier {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(SweepSegment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
