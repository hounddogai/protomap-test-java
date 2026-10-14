package com.acme.finance.investor.allocation.allocationitem;

public record MinimumAllocationExceptionAdjuster(double minimum) implements AllocationExceptionFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AllocationException item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
