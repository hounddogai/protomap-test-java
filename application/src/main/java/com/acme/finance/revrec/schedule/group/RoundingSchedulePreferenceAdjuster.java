package com.acme.finance.revrec.schedule.group;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSchedulePreferenceAdjuster(double step) implements SchedulePreferenceStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SchedulePreference item, double value) {
        return Numbers.roundTo(value, step);
    }
}
