package com.acme.finance.revrec.schedule.rule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingScheduleOverrideAdjuster(double step) implements PendingScheduleOverrideStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingScheduleOverride item, double value) {
        return Numbers.roundTo(value, step);
    }
}
