package com.acme.finance.leasing.remeasurement.window;

import java.util.List;

public record TieredCappedRemeasurementScheduleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CappedRemeasurementScheduleStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CappedRemeasurementSchedule item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
