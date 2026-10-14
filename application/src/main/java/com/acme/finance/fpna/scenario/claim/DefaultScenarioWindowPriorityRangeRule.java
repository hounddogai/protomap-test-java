package com.acme.finance.fpna.scenario.claim;

import java.util.ArrayList;
import java.util.List;

public record DefaultScenarioWindowPriorityRangeRule(int min, int max) implements DefaultScenarioWindowRule {
    @Override
    public List<String> check(DefaultScenarioWindow item) {
        int value = item.getPriority();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("priority %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
