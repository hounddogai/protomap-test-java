package com.acme.finance.fpna.scenario.claim;

import java.util.ArrayList;
import java.util.List;

public record LegacyScenarioRequestRequiredCodeRule(String message) implements LegacyScenarioRequestRule {
    @Override
    public List<String> check(LegacyScenarioRequest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
