package com.acme.finance.investor.allocation.pendingallocationadjustment;

public record MinimumAllocationRecordAdjuster(double minimum) implements AllocationRecordStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AllocationRecord item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
