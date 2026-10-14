package com.acme.finance.cashmgmt.forecast.plan;

import java.util.ArrayList;
import java.util.List;

public record RegionalForecastMilestoneFloorValueRangeRule(
        double min,
        double max) implements RegionalForecastMilestoneRule {
    @Override
    public List<String> check(RegionalForecastMilestone item) {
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
