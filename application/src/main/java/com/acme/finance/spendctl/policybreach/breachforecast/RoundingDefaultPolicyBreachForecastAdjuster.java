package com.acme.finance.spendctl.policybreach.breachforecast;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDefaultPolicyBreachForecastAdjuster(double step) implements DefaultPolicyBreachForecastModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DefaultPolicyBreachForecast item, double value) {
        return Numbers.roundTo(value, step);
    }
}
