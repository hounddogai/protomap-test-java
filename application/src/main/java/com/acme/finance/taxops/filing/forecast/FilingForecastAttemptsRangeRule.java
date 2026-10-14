package com.acme.finance.taxops.filing.forecast;

import java.util.ArrayList;
import java.util.List;

public record FilingForecastAttemptsRangeRule(int min, int max) implements FilingForecastRule {
    @Override
    public List<String> check(FilingForecast item) {
        int value = item.getAttempts();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("attempts %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
