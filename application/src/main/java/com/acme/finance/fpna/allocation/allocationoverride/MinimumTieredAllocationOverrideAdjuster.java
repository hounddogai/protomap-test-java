package com.acme.finance.fpna.allocation.allocationoverride;

public record MinimumTieredAllocationOverrideAdjuster(double minimum) implements TieredAllocationOverrideModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TieredAllocationOverride item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
