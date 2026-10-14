package com.acme.finance.fpna.scenario.proposal;

import java.util.ArrayList;
import java.util.List;

public record ScenarioBaselineRequiredNameRule(String message) implements ScenarioBaselineRule {
    @Override
    public List<String> check(ScenarioBaseline item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
