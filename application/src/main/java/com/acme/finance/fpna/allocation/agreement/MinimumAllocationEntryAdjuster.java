package com.acme.finance.fpna.allocation.agreement;

public record MinimumAllocationEntryAdjuster(double minimum) implements AllocationEntryStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AllocationEntry item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
