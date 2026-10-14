package com.acme.finance.fpna.allocation.estimate;

public record PercentAllocationThresholdAdjuster(double percent) implements AllocationThresholdModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AllocationThreshold item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
