package com.acme.finance.taxops.filing.allocation;

public record MinimumStrictFilingForecastAdjuster(double minimum) implements StrictFilingForecastStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StrictFilingForecast item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
