package com.acme.finance.taxops.filing.allocation;

import java.util.ArrayList;
import java.util.List;

public record StrictFilingForecastCreatedAtRangeRule(int min, int max) implements StrictFilingForecastRule {
    @Override
    public List<String> check(StrictFilingForecast item) {
        int value = item.getCreatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("created at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("created at %s is above %s", value, max));
        }
        return problems;
    }
}
