package com.acme.finance.regreport.filing.window;

import java.util.ArrayList;
import java.util.List;

public record FilingForecastExpiresAtRangeRule(int min, int max) implements FilingForecastRule {
    @Override
    public List<String> check(FilingForecast item) {
        int value = item.getExpiresAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("expires at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("expires at %s is above %s", value, max));
        }
        return problems;
    }
}
