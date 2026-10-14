package com.acme.finance.investor.allocation.claim;

public record MinimumAllocationRollupAdjuster(double minimum) implements AllocationRollupFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AllocationRollup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
