package com.acme.finance.fpna.scenario.forecast;

import java.util.ArrayList;
import java.util.List;

public record ScenarioForecastCurrencyLengthRule(int maxLength) implements ScenarioForecastRule {
    @Override
    public List<String> check(ScenarioForecast item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
