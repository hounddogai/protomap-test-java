package com.acme.finance.regreport.filing.window;

import java.util.ArrayList;
import java.util.List;

public record FilingForecastDurationMinutesRangeRule(int min, int max) implements FilingForecastRule {
    @Override
    public List<String> check(FilingForecast item) {
        int value = item.getDurationMinutes();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("duration minutes %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
