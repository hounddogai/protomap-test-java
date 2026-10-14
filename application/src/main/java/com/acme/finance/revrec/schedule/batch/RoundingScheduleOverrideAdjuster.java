package com.acme.finance.revrec.schedule.batch;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduleOverrideAdjuster(double step) implements ScheduleOverrideStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduleOverride item, double value) {
        return Numbers.roundTo(value, step);
    }
}
