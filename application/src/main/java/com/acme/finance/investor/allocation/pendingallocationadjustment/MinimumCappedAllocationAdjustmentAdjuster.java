package com.acme.finance.investor.allocation.pendingallocationadjustment;

public record MinimumCappedAllocationAdjustmentAdjuster(double minimum) implements CappedAllocationAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CappedAllocationAdjustment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
