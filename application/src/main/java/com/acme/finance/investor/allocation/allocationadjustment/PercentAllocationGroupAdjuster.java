package com.acme.finance.investor.allocation.allocationadjustment;

public record PercentAllocationGroupAdjuster(double percent) implements AllocationGroupFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AllocationGroup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
