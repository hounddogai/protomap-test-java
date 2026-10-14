package com.acme.finance.revrec.schedule.schedulenotice;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduleEntryAdjuster(double step) implements ScheduleEntryFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduleEntry item, double value) {
        return Numbers.roundTo(value, step);
    }
}
