package com.acme.finance.fpna.scenario.draft;

import java.util.ArrayList;
import java.util.List;

public record BatchedScenarioWindowRequiredTitleRule(String message) implements BatchedScenarioWindowRule {
    @Override
    public List<String> check(BatchedScenarioWindow item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
