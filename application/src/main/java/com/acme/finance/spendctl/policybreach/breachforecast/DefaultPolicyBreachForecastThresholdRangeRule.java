package com.acme.finance.spendctl.policybreach.breachforecast;

import java.util.ArrayList;
import java.util.List;

public record DefaultPolicyBreachForecastThresholdRangeRule(
        double min,
        double max) implements DefaultPolicyBreachForecastRule {
    @Override
    public List<String> check(DefaultPolicyBreachForecast item) {
        double value = item.getThreshold();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("threshold %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
