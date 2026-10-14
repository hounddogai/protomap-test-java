package com.acme.finance.cashmgmt.sweep.sweepnotice;

public record MinimumPrimarySweepForecastAdjuster(double minimum) implements PrimarySweepForecastModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PrimarySweepForecast item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
