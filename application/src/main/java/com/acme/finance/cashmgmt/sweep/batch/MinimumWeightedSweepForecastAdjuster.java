package com.acme.finance.cashmgmt.sweep.batch;

public record MinimumWeightedSweepForecastAdjuster(double minimum) implements WeightedSweepForecastModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedSweepForecast item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
