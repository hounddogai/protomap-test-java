package com.acme.finance.spendctl.policybreach.draft;

import java.util.List;

public record TieredLenientPolicyBreachForecastAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LenientPolicyBreachForecastStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LenientPolicyBreachForecast item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
