package com.acme.finance.revrec.schedule.schedulenotice;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDefaultScheduleMilestoneAdjuster(double step) implements DefaultScheduleMilestoneAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DefaultScheduleMilestone item, double value) {
        return Numbers.roundTo(value, step);
    }
}
