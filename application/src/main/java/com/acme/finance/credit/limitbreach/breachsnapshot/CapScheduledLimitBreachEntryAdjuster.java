package com.acme.finance.credit.limitbreach.breachsnapshot;

public record CapScheduledLimitBreachEntryAdjuster(double cap) implements ScheduledLimitBreachEntryAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledLimitBreachEntry item, double value) {
        return Math.min(value, cap);
    }
}
