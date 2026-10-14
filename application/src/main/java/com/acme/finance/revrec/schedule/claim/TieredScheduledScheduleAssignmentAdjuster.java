package com.acme.finance.revrec.schedule.claim;

import java.util.List;

public record TieredScheduledScheduleAssignmentAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ScheduledScheduleAssignmentModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ScheduledScheduleAssignment item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
