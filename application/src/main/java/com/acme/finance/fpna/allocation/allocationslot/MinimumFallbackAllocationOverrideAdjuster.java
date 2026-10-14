package com.acme.finance.fpna.allocation.allocationslot;

public record MinimumFallbackAllocationOverrideAdjuster(double minimum) implements FallbackAllocationOverrideModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackAllocationOverride item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
