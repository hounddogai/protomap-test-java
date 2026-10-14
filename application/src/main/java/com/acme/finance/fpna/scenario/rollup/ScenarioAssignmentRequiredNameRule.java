package com.acme.finance.fpna.scenario.rollup;

import java.util.ArrayList;
import java.util.List;

public record ScenarioAssignmentRequiredNameRule(String message) implements ScenarioAssignmentRule {
    @Override
    public List<String> check(ScenarioAssignment item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
