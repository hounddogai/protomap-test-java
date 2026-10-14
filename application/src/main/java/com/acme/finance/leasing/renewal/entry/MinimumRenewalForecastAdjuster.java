package com.acme.finance.leasing.renewal.entry;

public record MinimumRenewalForecastAdjuster(double minimum) implements RenewalForecastFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RenewalForecast item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
