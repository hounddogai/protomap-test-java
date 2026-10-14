package com.acme.finance.fpna.allocation.mapping;

public record MinimumScheduledAllocationProfileAdjuster(double minimum) implements ScheduledAllocationProfileAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledAllocationProfile item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
