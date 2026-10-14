package com.acme.finance.investor.allocation.assignment;

public record MinimumAllocationBundleAdjuster(double minimum) implements AllocationBundleAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AllocationBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
