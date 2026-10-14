package com.acme.finance.fpna.scenario.variance;

import java.util.ArrayList;
import java.util.List;

public record ScenarioOverrideRequiredLabelRule(String message) implements ScenarioOverrideRule {
    @Override
    public List<String> check(ScenarioOverride item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
