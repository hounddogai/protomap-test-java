package com.acme.finance.credit.covenant.cycle;

public record MinimumLegacyCovenantForecastAdjuster(double minimum) implements LegacyCovenantForecastFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LegacyCovenantForecast item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
