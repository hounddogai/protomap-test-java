package com.acme.finance.revrec.schedule.segment;

import java.util.List;

public record TieredScheduleSegmentAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ScheduleSegmentModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ScheduleSegment item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
