package com.acme.finance.investor.allocation.entry;

public record MinimumAllocationEntryAdjuster(double minimum) implements AllocationEntryAdjuster {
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
