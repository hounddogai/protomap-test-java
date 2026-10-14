package com.acme.finance.cashmgmt.forecast.policy;

public record MinimumForecastScoreAdjuster(double minimum) implements ForecastScoreFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ForecastScore item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
