package com.acme.finance.fpna.scenario.claim;

import java.util.ArrayList;
import java.util.List;

public record DefaultScenarioWindowRequiredSourceRule(String message) implements DefaultScenarioWindowRule {
    @Override
    public List<String> check(DefaultScenarioWindow item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
