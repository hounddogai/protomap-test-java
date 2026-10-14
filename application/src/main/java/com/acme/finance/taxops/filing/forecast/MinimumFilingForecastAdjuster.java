package com.acme.finance.taxops.filing.forecast;

public record MinimumFilingForecastAdjuster(double minimum) implements FilingForecastAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FilingForecast item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
