package com.acme.finance.cashmgmt.forecast.budget;

import java.util.ArrayList;
import java.util.List;

public record BatchedForecastExceptionStartsAtRangeRule(int min, int max) implements BatchedForecastExceptionRule {
    @Override
    public List<String> check(BatchedForecastException item) {
        int value = item.getStartsAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("starts at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("starts at %s is above %s", value, max));
        }
        return problems;
    }
}
