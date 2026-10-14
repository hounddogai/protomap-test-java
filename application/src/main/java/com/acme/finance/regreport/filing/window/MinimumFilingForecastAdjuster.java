package com.acme.finance.regreport.filing.window;

public record MinimumFilingForecastAdjuster(double minimum) implements FilingForecastStep {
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
