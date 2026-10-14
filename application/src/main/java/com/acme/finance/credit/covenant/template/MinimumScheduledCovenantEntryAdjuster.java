package com.acme.finance.credit.covenant.template;

public record MinimumScheduledCovenantEntryAdjuster(double minimum) implements ScheduledCovenantEntryFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledCovenantEntry item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
