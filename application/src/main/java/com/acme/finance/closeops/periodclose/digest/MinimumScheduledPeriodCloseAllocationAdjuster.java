package com.acme.finance.closeops.periodclose.digest;

public record MinimumScheduledPeriodCloseAllocationAdjuster(
        double minimum) implements ScheduledPeriodCloseAllocationFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledPeriodCloseAllocation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
