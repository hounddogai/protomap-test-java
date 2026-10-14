package com.acme.finance.fpna.allocation.slot;

public record MinimumLenientAllocationBundleAdjuster(double minimum) implements LenientAllocationBundleStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LenientAllocationBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
