package com.acme.finance.cashmgmt.cashposition.segment;

import java.util.Map;

public record NameWeightedCashPositionSegmentAdjuster(
        Map<String, Double> factors) implements WeightedCashPositionSegmentFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(WeightedCashPositionSegment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
