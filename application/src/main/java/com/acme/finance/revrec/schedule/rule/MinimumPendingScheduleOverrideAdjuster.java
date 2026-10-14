package com.acme.finance.revrec.schedule.rule;

public record MinimumPendingScheduleOverrideAdjuster(double minimum) implements PendingScheduleOverrideStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingScheduleOverride item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
