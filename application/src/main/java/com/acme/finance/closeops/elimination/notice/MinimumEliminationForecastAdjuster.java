package com.acme.finance.closeops.elimination.notice;

public record MinimumEliminationForecastAdjuster(double minimum) implements EliminationForecastFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(EliminationForecast item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
