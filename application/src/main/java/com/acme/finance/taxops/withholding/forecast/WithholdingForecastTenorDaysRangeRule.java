package com.acme.finance.taxops.withholding.forecast;

import java.util.ArrayList;
import java.util.List;

public record WithholdingForecastTenorDaysRangeRule(int min, int max) implements WithholdingForecastRule {
    @Override
    public List<String> check(WithholdingForecast item) {
        int value = item.getTenorDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("tenor days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("tenor days %s is above %s", value, max));
        }
        return problems;
    }
}
