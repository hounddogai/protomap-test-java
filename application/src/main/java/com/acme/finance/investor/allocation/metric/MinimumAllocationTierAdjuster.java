package com.acme.finance.investor.allocation.metric;

public record MinimumAllocationTierAdjuster(double minimum) implements AllocationTierStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AllocationTier item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
