package com.acme.finance.credit.limitbreach.breachsnapshot;

public record MinimumScheduledLimitBreachEntryAdjuster(double minimum) implements ScheduledLimitBreachEntryAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledLimitBreachEntry item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
