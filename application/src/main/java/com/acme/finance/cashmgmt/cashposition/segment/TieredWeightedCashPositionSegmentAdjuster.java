package com.acme.finance.cashmgmt.cashposition.segment;

import java.util.List;

public record TieredWeightedCashPositionSegmentAdjuster(
        List<Double> bounds,
        List<Double> rates) implements WeightedCashPositionSegmentFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(WeightedCashPositionSegment item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
