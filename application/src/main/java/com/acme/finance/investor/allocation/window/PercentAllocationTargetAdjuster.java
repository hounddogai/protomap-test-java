package com.acme.finance.investor.allocation.window;

public record PercentAllocationTargetAdjuster(double percent) implements AllocationTargetAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AllocationTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
