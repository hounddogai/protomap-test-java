package com.acme.finance.spendctl.policybreach.breachforecast;

import java.util.List;

public record TieredDefaultPolicyBreachForecastAdjuster(
        List<Double> bounds,
        List<Double> rates) implements DefaultPolicyBreachForecastModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(DefaultPolicyBreachForecast item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
