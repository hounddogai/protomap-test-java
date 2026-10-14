package com.acme.finance.credit.limitbreach.bundle;

public record MinimumScheduledLimitBreachSegmentAdjuster(double minimum) implements ScheduledLimitBreachSegmentStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledLimitBreachSegment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
