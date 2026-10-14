package com.acme.finance.revrec.schedule.threshold;

public record PercentPrimarySchedulePreferenceAdjuster(double percent) implements PrimarySchedulePreferenceStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimarySchedulePreference item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
