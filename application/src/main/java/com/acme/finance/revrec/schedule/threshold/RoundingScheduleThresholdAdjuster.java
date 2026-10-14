package com.acme.finance.revrec.schedule.threshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduleThresholdAdjuster(double step) implements ScheduleThresholdStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduleThreshold item, double value) {
        return Numbers.roundTo(value, step);
    }
}
