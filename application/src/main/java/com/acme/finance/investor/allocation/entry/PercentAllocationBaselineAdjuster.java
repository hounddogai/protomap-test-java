package com.acme.finance.investor.allocation.entry;

public record PercentAllocationBaselineAdjuster(double percent) implements AllocationBaselineModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AllocationBaseline item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
