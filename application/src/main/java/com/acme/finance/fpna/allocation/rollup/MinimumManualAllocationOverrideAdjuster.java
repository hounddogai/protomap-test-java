package com.acme.finance.fpna.allocation.rollup;

public record MinimumManualAllocationOverrideAdjuster(double minimum) implements ManualAllocationOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualAllocationOverride item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
