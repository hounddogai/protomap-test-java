package com.acme.finance.closeops.elimination.notice;

import java.util.ArrayList;
import java.util.List;

public record EliminationForecastWindowDaysRangeRule(int min, int max) implements EliminationForecastRule {
    @Override
    public List<String> check(EliminationForecast item) {
        int value = item.getWindowDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("window days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
