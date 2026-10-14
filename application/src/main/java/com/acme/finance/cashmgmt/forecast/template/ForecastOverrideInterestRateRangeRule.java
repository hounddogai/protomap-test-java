package com.acme.finance.cashmgmt.forecast.template;

import java.util.ArrayList;
import java.util.List;

public record ForecastOverrideInterestRateRangeRule(double min, double max) implements ForecastOverrideRule {
    @Override
    public List<String> check(ForecastOverride item) {
        double value = item.getInterestRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("interest rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("interest rate %s is above %s", value, max));
        }
        return problems;
    }
}
