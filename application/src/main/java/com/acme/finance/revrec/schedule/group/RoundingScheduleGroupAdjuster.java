package com.acme.finance.revrec.schedule.group;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduleGroupAdjuster(double step) implements ScheduleGroupStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduleGroup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
