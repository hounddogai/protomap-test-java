package com.acme.finance.fpna.scenario.forecast;

import java.util.ArrayList;
import java.util.List;

public record ScenarioForecastGraceDaysRangeRule(int min, int max) implements ScenarioForecastRule {
    @Override
    public List<String> check(ScenarioForecast item) {
        int value = item.getGraceDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("grace days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
