package com.acme.finance.regreport.statutoryreturn.digest;

public record MinimumStatutoryReturnForecastAdjuster(double minimum) implements StatutoryReturnForecastFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StatutoryReturnForecast item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
