package com.acme.finance.leasing.remeasurement.window;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedRemeasurementScheduleAdjuster(double step) implements CappedRemeasurementScheduleStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedRemeasurementSchedule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
