package com.acme.finance.fpna.allocation.slot;

public record MinimumRegionalAllocationProfileAdjuster(double minimum) implements RegionalAllocationProfileFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalAllocationProfile item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
