package com.acme.finance.cashmgmt.forecast.target;

import java.util.ArrayList;
import java.util.List;

public record RollingForecastTargetInterestRateRangeRule(double min, double max) implements RollingForecastTargetRule {
    @Override
    public List<String> check(RollingForecastTarget item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
