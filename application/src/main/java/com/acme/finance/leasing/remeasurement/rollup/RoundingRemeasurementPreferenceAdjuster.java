package com.acme.finance.leasing.remeasurement.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRemeasurementPreferenceAdjuster(double step) implements RemeasurementPreferenceStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RemeasurementPreference item, double value) {
        return Numbers.roundTo(value, step);
    }
}
