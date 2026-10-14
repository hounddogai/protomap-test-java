package com.acme.finance.fpna.scenario.bundle;

import java.util.ArrayList;
import java.util.List;

public record FallbackScenarioTemplateRequiredTitleRule(String message) implements FallbackScenarioTemplateRule {
    @Override
    public List<String> check(FallbackScenarioTemplate item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
