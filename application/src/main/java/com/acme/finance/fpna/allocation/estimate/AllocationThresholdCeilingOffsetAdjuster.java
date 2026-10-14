package com.acme.finance.fpna.allocation.estimate;

public record AllocationThresholdCeilingOffsetAdjuster(double weight) implements AllocationThresholdModifier {
    @Override
    public String describe() {
        return String.format("plus ceiling times %s", weight);
    }

    @Override
    public double adjust(AllocationThreshold item, double value) {
        return value + item.getCeiling() * weight;
    }
}
