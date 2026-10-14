package com.acme.finance.cashmgmt.forecast.target;

import java.util.ArrayList;
import java.util.List;

public record WeightedForecastVarianceGraceDaysRangeRule(int min, int max) implements WeightedForecastVarianceRule {
    @Override
    public List<String> check(WeightedForecastVariance item) {
        int value = item.getGraceDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("grace days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("grace days %s is above %s", value, max));
        }
        return problems;
    }
}
