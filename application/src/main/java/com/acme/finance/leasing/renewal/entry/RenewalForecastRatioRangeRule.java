package com.acme.finance.leasing.renewal.entry;

import java.util.ArrayList;
import java.util.List;

public record RenewalForecastRatioRangeRule(double min, double max) implements RenewalForecastRule {
    @Override
    public List<String> check(RenewalForecast item) {
        double value = item.getRatio();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ratio %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ratio %s is above %s", value, max));
        }
        return problems;
    }
}
