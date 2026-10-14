package com.acme.finance.fpna.scenario.draft;

import java.util.ArrayList;
import java.util.List;

public record RollingScenarioBundleRetriesRangeRule(int min, int max) implements RollingScenarioBundleRule {
    @Override
    public List<String> check(RollingScenarioBundle item) {
        int value = item.getRetries();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("retries %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
