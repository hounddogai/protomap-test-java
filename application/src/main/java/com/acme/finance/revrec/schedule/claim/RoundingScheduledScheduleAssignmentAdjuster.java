package com.acme.finance.revrec.schedule.claim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledScheduleAssignmentAdjuster(double step) implements ScheduledScheduleAssignmentModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledScheduleAssignment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
