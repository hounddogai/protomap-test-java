package com.acme.finance.fpna.variance.forecast;

public record MinimumVarianceForecastAdjuster(double minimum) implements VarianceForecastAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(VarianceForecast item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
