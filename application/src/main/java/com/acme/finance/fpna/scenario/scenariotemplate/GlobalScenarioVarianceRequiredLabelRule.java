package com.acme.finance.fpna.scenario.scenariotemplate;

import java.util.ArrayList;
import java.util.List;

public record GlobalScenarioVarianceRequiredLabelRule(String message) implements GlobalScenarioVarianceRule {
    @Override
    public List<String> check(GlobalScenarioVariance item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
