package com.acme.finance.investor.allocation.allocationadjustment;

public record MinimumAllocationGroupAdjuster(double minimum) implements AllocationGroupFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AllocationGroup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
