package com.acme.finance.leasing.remeasurement.score;

import java.util.ArrayList;
import java.util.List;

public record LenientRemeasurementForecastDurationMinutesRangeRule(
        int min,
        int max) implements LenientRemeasurementForecastRule {
    @Override
    public List<String> check(LenientRemeasurementForecast item) {
        int value = item.getDurationMinutes();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("duration minutes %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("duration minutes %s is above %s", value, max));
        }
        return problems;
    }
}
