package com.acme.finance.leasing.remeasurement.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRemeasurementScheduleAdjuster(double step) implements RemeasurementScheduleModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RemeasurementSchedule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
