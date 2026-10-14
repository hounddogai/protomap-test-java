package com.acme.finance.regreport.statutoryreturn.returnestimate;

public record MinimumStrictStatutoryReturnForecastAdjuster(
        double minimum) implements StrictStatutoryReturnForecastStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StrictStatutoryReturnForecast item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
