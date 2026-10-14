package com.acme.finance.fpna.scenario.audit;

import java.util.ArrayList;
import java.util.List;

public record ScenarioSnapshotRequiredDescriptionRule(String message) implements ScenarioSnapshotRule {
    @Override
    public List<String> check(ScenarioSnapshot item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
