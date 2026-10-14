package com.acme.finance.fpna.planversion.recorditem;

public record CapWeightedPlanVersionSegmentAdjuster(double cap) implements WeightedPlanVersionSegmentFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedPlanVersionSegment item, double value) {
        return Math.min(value, cap);
    }
}
