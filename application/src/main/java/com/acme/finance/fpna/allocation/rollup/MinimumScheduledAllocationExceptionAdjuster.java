package com.acme.finance.fpna.allocation.rollup;

public record MinimumScheduledAllocationExceptionAdjuster(
        double minimum) implements ScheduledAllocationExceptionModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledAllocationException item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
