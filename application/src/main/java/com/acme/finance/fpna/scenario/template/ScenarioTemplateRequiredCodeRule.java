package com.acme.finance.fpna.scenario.template;

import java.util.ArrayList;
import java.util.List;

public record ScenarioTemplateRequiredCodeRule(String message) implements ScenarioTemplateRule {
    @Override
    public List<String> check(ScenarioTemplate item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
