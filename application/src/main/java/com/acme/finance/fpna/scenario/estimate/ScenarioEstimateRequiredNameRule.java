package com.acme.finance.fpna.scenario.estimate;

import java.util.ArrayList;
import java.util.List;

public record ScenarioEstimateRequiredNameRule(String message) implements ScenarioEstimateRule {
    @Override
    public List<String> check(ScenarioEstimate item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
