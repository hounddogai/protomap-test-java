package com.acme.finance.revrec.schedule.group;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduleBundleAdjuster(double step) implements ScheduleBundleAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduleBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
