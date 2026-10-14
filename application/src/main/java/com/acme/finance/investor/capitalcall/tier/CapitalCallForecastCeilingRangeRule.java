package com.acme.finance.investor.capitalcall.tier;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallForecastCeilingRangeRule(double min, double max) implements CapitalCallForecastRule {
    @Override
    public List<String> check(CapitalCallForecast item) {
        double value = item.getCeiling();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ceiling %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ceiling %s is above %s", value, max));
        }
        return problems;
    }
}
