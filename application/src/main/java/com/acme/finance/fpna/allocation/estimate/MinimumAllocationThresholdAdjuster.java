package com.acme.finance.fpna.allocation.estimate;

public record MinimumAllocationThresholdAdjuster(double minimum) implements AllocationThresholdModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AllocationThreshold item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
