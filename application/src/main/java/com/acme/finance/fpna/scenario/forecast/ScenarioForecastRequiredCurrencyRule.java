package com.acme.finance.fpna.scenario.forecast;

import java.util.ArrayList;
import java.util.List;

public record ScenarioForecastRequiredCurrencyRule(String message) implements ScenarioForecastRule {
    @Override
    public List<String> check(ScenarioForecast item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
