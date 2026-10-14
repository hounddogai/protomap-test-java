package com.acme.finance.fpna.scenario.variance;

import java.util.ArrayList;
import java.util.List;

public record SeasonalScenarioSnapshotRequiredOwnerIdRule(String message) implements SeasonalScenarioSnapshotRule {
    @Override
    public List<String> check(SeasonalScenarioSnapshot item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
