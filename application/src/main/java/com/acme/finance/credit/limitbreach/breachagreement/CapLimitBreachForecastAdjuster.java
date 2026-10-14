package com.acme.finance.credit.limitbreach.breachagreement;

public record CapLimitBreachForecastAdjuster(double cap) implements LimitBreachForecastAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LimitBreachForecast item, double value) {
        return Math.min(value, cap);
    }
}
