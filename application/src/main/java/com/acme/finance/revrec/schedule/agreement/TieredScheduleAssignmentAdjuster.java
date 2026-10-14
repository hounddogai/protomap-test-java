package com.acme.finance.revrec.schedule.agreement;

import java.util.List;

public record TieredScheduleAssignmentAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ScheduleAssignmentModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ScheduleAssignment item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
