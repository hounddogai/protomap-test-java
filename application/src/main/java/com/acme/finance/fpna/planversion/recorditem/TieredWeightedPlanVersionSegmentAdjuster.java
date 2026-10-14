package com.acme.finance.fpna.planversion.recorditem;

import java.util.List;

public record TieredWeightedPlanVersionSegmentAdjuster(
        List<Double> bounds,
        List<Double> rates) implements WeightedPlanVersionSegmentFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(WeightedPlanVersionSegment item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
