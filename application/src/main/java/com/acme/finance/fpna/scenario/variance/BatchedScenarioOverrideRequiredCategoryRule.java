package com.acme.finance.fpna.scenario.variance;

import java.util.ArrayList;
import java.util.List;

public record BatchedScenarioOverrideRequiredCategoryRule(String message) implements BatchedScenarioOverrideRule {
    @Override
    public List<String> check(BatchedScenarioOverride item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
