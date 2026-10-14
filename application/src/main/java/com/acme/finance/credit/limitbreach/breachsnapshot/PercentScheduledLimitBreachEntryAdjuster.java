package com.acme.finance.credit.limitbreach.breachsnapshot;

public record PercentScheduledLimitBreachEntryAdjuster(double percent) implements ScheduledLimitBreachEntryAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduledLimitBreachEntry item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
