package com.acme.finance.closeops.periodclose.claim;

public record MinimumPeriodCloseAllocationAdjuster(double minimum) implements PeriodCloseAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PeriodCloseAllocation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
