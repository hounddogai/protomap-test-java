package com.acme.finance.cashmgmt.forecast.slot;

import java.util.ArrayList;
import java.util.List;

public record ForecastRuleFxRateRangeRule(double min, double max) implements ForecastRuleRule {
    @Override
    public List<String> check(ForecastRule item) {
        double value = item.getFxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("fx rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
