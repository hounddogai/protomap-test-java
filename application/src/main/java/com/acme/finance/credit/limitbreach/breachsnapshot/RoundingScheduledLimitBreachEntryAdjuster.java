package com.acme.finance.credit.limitbreach.breachsnapshot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledLimitBreachEntryAdjuster(double step) implements ScheduledLimitBreachEntryAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledLimitBreachEntry item, double value) {
        return Numbers.roundTo(value, step);
    }
}
