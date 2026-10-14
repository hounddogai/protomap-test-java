package com.acme.finance.revrec.schedule.globalschedulebatch;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveScheduleForecastFloorValueRangeRule(
        double min,
        double max) implements AdaptiveScheduleForecastRule {
    @Override
    public List<String> check(AdaptiveScheduleForecast item) {
        double value = item.getFloorValue();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("floor value %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("floor value %s is above %s", value, max));
        }
        return problems;
    }
}
