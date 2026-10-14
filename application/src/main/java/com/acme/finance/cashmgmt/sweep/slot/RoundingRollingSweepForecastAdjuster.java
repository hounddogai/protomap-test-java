package com.acme.finance.cashmgmt.sweep.slot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingSweepForecastAdjuster(double step) implements RollingSweepForecastModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingSweepForecast item, double value) {
        return Numbers.roundTo(value, step);
    }
}
