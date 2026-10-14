package com.acme.finance.taxops.filing.filingforecast;

public record MinimumPendingFilingForecastAdjuster(double minimum) implements PendingFilingForecastModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingFilingForecast item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
