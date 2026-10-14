package com.acme.finance.fpna.planversion.recorditem;

public record MinimumWeightedPlanVersionSegmentAdjuster(double minimum) implements WeightedPlanVersionSegmentFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedPlanVersionSegment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
