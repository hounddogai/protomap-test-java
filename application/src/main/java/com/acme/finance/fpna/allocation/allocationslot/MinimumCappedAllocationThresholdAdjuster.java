package com.acme.finance.fpna.allocation.allocationslot;

public record MinimumCappedAllocationThresholdAdjuster(double minimum) implements CappedAllocationThresholdStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CappedAllocationThreshold item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
