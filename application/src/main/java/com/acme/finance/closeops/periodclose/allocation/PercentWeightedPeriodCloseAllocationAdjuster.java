package com.acme.finance.closeops.periodclose.allocation;

public record PercentWeightedPeriodCloseAllocationAdjuster(
        double percent) implements WeightedPeriodCloseAllocationFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WeightedPeriodCloseAllocation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
