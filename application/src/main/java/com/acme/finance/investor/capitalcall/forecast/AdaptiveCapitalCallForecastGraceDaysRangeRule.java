package com.acme.finance.investor.capitalcall.forecast;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveCapitalCallForecastGraceDaysRangeRule(
        int min,
        int max) implements AdaptiveCapitalCallForecastRule {
    @Override
    public List<String> check(AdaptiveCapitalCallForecast item) {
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
