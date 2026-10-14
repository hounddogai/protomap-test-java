package com.acme.finance.fpna.scenario.variance;

import java.util.ArrayList;
import java.util.List;

public record ScenarioVarianceEndsAtRangeRule(int min, int max) implements ScenarioVarianceRule {
    @Override
    public List<String> check(ScenarioVariance item) {
        int value = item.getEndsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ends at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
