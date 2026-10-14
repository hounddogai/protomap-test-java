package com.acme.finance.revrec.schedule.group;

public record PercentSchedulePreferenceAdjuster(double percent) implements SchedulePreferenceStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SchedulePreference item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
