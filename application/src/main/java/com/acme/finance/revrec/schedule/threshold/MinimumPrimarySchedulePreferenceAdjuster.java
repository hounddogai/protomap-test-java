package com.acme.finance.revrec.schedule.threshold;

public record MinimumPrimarySchedulePreferenceAdjuster(double minimum) implements PrimarySchedulePreferenceStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PrimarySchedulePreference item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
