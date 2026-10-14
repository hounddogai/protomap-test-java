package com.acme.finance.credit.limitbreach.bundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledLimitBreachSegmentAdjuster(double step) implements ScheduledLimitBreachSegmentStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledLimitBreachSegment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
