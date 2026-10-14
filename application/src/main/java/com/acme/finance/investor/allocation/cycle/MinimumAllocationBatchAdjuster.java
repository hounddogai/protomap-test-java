package com.acme.finance.investor.allocation.cycle;

public record MinimumAllocationBatchAdjuster(double minimum) implements AllocationBatchFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AllocationBatch item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
