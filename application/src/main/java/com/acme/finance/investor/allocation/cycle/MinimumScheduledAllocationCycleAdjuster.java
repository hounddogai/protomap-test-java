package com.acme.finance.investor.allocation.cycle;

public record MinimumScheduledAllocationCycleAdjuster(double minimum) implements ScheduledAllocationCycleAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledAllocationCycle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
