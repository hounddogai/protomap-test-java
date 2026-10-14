package com.acme.finance.cashmgmt.forecast.exception;

import java.util.ArrayList;
import java.util.List;

public record StrictForecastMetricSequenceRangeRule(int min, int max) implements StrictForecastMetricRule {
    @Override
    public List<String> check(StrictForecastMetric item) {
        int value = item.getSequence();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("sequence %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("sequence %s is above %s", value, max));
        }
        return problems;
    }
}
