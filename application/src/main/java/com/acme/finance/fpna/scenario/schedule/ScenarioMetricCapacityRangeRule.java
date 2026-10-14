package com.acme.finance.fpna.scenario.schedule;

import java.util.ArrayList;
import java.util.List;

public record ScenarioMetricCapacityRangeRule(int min, int max) implements ScenarioMetricRule {
    @Override
    public List<String> check(ScenarioMetric item) {
        int value = item.getCapacity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("capacity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
