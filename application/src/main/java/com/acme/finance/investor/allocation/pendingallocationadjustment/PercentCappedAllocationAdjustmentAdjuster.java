package com.acme.finance.investor.allocation.pendingallocationadjustment;

public record PercentCappedAllocationAdjustmentAdjuster(double percent) implements CappedAllocationAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CappedAllocationAdjustment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
