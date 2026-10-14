package com.acme.finance.credit.limitbreach.bundle;

public record CapScheduledLimitBreachSegmentAdjuster(double cap) implements ScheduledLimitBreachSegmentStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledLimitBreachSegment item, double value) {
        return Math.min(value, cap);
    }
}
