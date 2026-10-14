package com.acme.finance.investor.allocation.assignment;

public record PercentAllocationBundleAdjuster(double percent) implements AllocationBundleAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AllocationBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
