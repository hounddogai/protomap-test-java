package com.acme.finance.fpna.scenario.claim;

import java.util.ArrayList;
import java.util.List;

public record CappedScenarioMilestoneRequiredExternalRefRule(String message) implements CappedScenarioMilestoneRule {
    @Override
    public List<String> check(CappedScenarioMilestone item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
