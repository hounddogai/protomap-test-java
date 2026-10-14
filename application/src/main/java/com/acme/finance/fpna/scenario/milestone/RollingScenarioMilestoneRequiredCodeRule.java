package com.acme.finance.fpna.scenario.milestone;

import java.util.ArrayList;
import java.util.List;

public record RollingScenarioMilestoneRequiredCodeRule(String message) implements RollingScenarioMilestoneRule {
    @Override
    public List<String> check(RollingScenarioMilestone item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
