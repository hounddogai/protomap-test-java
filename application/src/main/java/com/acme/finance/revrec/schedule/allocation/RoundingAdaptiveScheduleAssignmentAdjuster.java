package com.acme.finance.revrec.schedule.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAdaptiveScheduleAssignmentAdjuster(double step) implements AdaptiveScheduleAssignmentFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AdaptiveScheduleAssignment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
