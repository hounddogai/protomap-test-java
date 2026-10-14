package com.acme.finance.fpna.scenario.scenariotemplate;

import java.util.ArrayList;
import java.util.List;

public record GlobalScenarioVarianceRequiredCurrencyRule(String message) implements GlobalScenarioVarianceRule {
    @Override
    public List<String> check(GlobalScenarioVariance item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
