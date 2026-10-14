package com.acme.finance.revrec.schedule.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduleTargetAdjuster(double step) implements ScheduleTargetModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduleTarget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
