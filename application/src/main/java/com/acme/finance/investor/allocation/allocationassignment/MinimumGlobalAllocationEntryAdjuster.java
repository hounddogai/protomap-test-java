package com.acme.finance.investor.allocation.allocationassignment;

public record MinimumGlobalAllocationEntryAdjuster(double minimum) implements GlobalAllocationEntryFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalAllocationEntry item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
