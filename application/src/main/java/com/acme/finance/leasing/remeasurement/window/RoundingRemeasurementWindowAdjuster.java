package com.acme.finance.leasing.remeasurement.window;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRemeasurementWindowAdjuster(double step) implements RemeasurementWindowModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RemeasurementWindow item, double value) {
        return Numbers.roundTo(value, step);
    }
}
