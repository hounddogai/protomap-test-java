package com.acme.finance.closeops.periodclose.forecast;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseForecastMaximumRangeRule(double min, double max) implements PeriodCloseForecastRule {
    @Override
    public List<String> check(PeriodCloseForecast item) {
        double value = item.getMaximum();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("maximum %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("maximum %s is above %s", value, max));
        }
        return problems;
    }
}
