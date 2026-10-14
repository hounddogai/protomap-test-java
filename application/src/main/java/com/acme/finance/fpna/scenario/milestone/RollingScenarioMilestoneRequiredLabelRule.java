package com.acme.finance.fpna.scenario.milestone;

import java.util.ArrayList;
import java.util.List;

public record RollingScenarioMilestoneRequiredLabelRule(String message) implements RollingScenarioMilestoneRule {
    @Override
    public List<String> check(RollingScenarioMilestone item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
