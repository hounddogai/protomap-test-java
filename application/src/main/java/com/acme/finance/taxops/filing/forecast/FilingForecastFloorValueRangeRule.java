package com.acme.finance.taxops.filing.forecast;

import java.util.ArrayList;
import java.util.List;

public record FilingForecastFloorValueRangeRule(double min, double max) implements FilingForecastRule {
    @Override
    public List<String> check(FilingForecast item) {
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
