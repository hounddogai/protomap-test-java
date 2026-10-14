package com.acme.finance.credit.limitbreach.breachagreement;

public record MinimumLimitBreachForecastAdjuster(double minimum) implements LimitBreachForecastAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LimitBreachForecast item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
