package com.acme.finance.revrec.schedule.segment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduleSegmentAdjuster(double step) implements ScheduleSegmentModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduleSegment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
