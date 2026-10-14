package com.acme.finance.cashmgmt.sweep.slot;

public record MinimumRollingSweepForecastAdjuster(double minimum) implements RollingSweepForecastModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingSweepForecast item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
