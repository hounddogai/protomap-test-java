package com.acme.finance.investor.nav.navcheckpoint;

public record MinimumNavForecastAdjuster(double minimum) implements NavForecastStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(NavForecast item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
