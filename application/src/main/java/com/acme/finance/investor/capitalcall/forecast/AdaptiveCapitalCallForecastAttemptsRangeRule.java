package com.acme.finance.investor.capitalcall.forecast;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveCapitalCallForecastAttemptsRangeRule(
        int min,
        int max) implements AdaptiveCapitalCallForecastRule {
    @Override
    public List<String> check(AdaptiveCapitalCallForecast item) {
        int value = item.getAttempts();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("attempts %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("attempts %s is above %s", value, max));
        }
        return problems;
    }
}
